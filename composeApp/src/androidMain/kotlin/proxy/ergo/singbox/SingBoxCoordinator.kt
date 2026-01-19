package proxy.ergo.singbox

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.ParcelFileDescriptor
import android.os.PowerManager
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import ergo.composeapp.generated.resources.Res
import ergo.composeapp.generated.resources.active
import ergo.composeapp.generated.resources.starting
import io.nekohasekai.libbox.CommandServer
import io.nekohasekai.libbox.CommandServerHandler
import io.nekohasekai.libbox.Libbox
import io.nekohasekai.libbox.OverrideOptions
import io.nekohasekai.libbox.PlatformInterface
import io.nekohasekai.libbox.SystemProxyStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import proxy.ergo.coroutines.AppDispatchers
import proxy.ergo.settings.SettingsRepository
import proxy.ergo.singbox.data.SingBoxConfigurationRepository
import proxy.ergo.singbox.data.SingBoxStatusRepository
import proxy.ergo.singbox.data.models.SingBoxServiceError
import proxy.ergo.singbox.data.models.SingBoxServiceState.Active
import proxy.ergo.singbox.data.models.SingBoxServiceState.Destroyed
import proxy.ergo.singbox.data.models.SingBoxServiceState.Starting
import proxy.ergo.singbox.data.models.SingBoxServiceState.Stopped
import proxy.ergo.singbox.data.models.SingBoxServiceState.Stopping
import proxy.ergo.singbox.service.SingBoxServiceForegroundDelegate
import proxy.ergo.stub.minimalConfig
import proxy.ergo.utils.IntentAction
import proxy.ergo.utils.dispose
import proxy.ergo.utils.hasPermission

class SingBoxCoordinator(
  private val platformInterface: PlatformInterface,
  private val statusRepository: SingBoxStatusRepository,
  private val foregroundDelegate: SingBoxServiceForegroundDelegate,
  private val statusTracker: SingBoxStatusTracker,

  private val settingsRepository: SettingsRepository,
  private val configurationRepository: SingBoxConfigurationRepository,

  private val dispatchers: AppDispatchers,
  private val scope: CoroutineScope,

  private val context: Context,
  private val powerManager: PowerManager,

  private val stopService: () -> Unit,
) {

  var fileDescriptor: ParcelFileDescriptor? = null

  private var lifecycleReceiver: LifecycleReceiver? = null
  private var commandServer: CommandServer? = null

  fun createAndStart() {
    if (!statusRepository.exchangeAtMostState(expected = Destroyed, new = Starting)) return

    configurationRepository.startedByUser = true

    registerLifecycleReceiver()

    scope.launch(dispatchers.mainImmediate) {
      runCatching {
        createAndStartCommandServer()
      }.onFailure { error ->
        destroyOnError(
          error = SingBoxServiceError.StartCommandServer(
            message = error.message,
            cause = error,
          )
        )
      }.onSuccess { commandServer ->
        startOrReloadCore(commandServer)
      }
    }
  }

  private suspend fun startOrReloadCore(
    commandServer: CommandServer,
    isReloading: Boolean = false,
  ) {
    if (!isReloading) {
      foregroundDelegate.ensureForeground(notificationTextId = Res.string.starting)
//      DefaultNetworkMonitor.start()
      Libbox.setMemoryLimit(!settingsRepository.disableMemoryLimit())
    }

    runCatching {
      commandServer.startOrReloadService(
        minimalConfig,
        OverrideOptions(),
      )
    }.onFailure { e ->
      return destroyOnError(SingBoxServiceError.StartService(e.message, e))
    }

    commandServer.onMissingPermissions { error ->
      commandServer.closeService()
      return destroyOnError(error = error)
    }

    statusRepository.updateState(Active)

    if (!isReloading) {
      foregroundDelegate.ensureForeground(notificationTextId = Res.string.active)
      statusTracker.startTracking()
    }
  }

  private suspend fun stopCore(commandServer: CommandServer): Unit {
    val descriptor = fileDescriptor ?: return
    descriptor.close()
    fileDescriptor = null

    statusTracker.stopTracking()
    foregroundDelegate.stopForeground()

    statusRepository.updateState(Stopped)

    runCatching {
      commandServer.closeService()
    }.onFailure { e ->
      commandServer.setError("Error on stop core: ${e.message}")
    }
  }

  fun stop() {
    if (!statusRepository.exchangeAtLeastState(expected = Active, new = Stopping)) return

    scope.launch(dispatchers.default) {
      commandServer?.let { commandServer -> stopCore(commandServer) }

//      DefaultNetworkMonitor.stop()

      commandServer?.dispose(CommandServer::refnum) {
        close()
        commandServer = null
      }

      unregisterLifecycleReceiver()

      configurationRepository.startedByUser = false

      statusRepository.updateState(Destroyed)
    }
  }

  private suspend fun destroyOnError(error: SingBoxServiceError) {
    statusTracker.stopTracking()
    foregroundDelegate.stopForeground()

    unregisterLifecycleReceiver()

    configurationRepository.startedByUser = false

    statusRepository.handleError(error)
  }

  private fun createAndStartCommandServer(): CommandServer {
    commandServer?.let { return it }

    val commandServer = CommandServer(
      SingBoxCommandServerHandler(),
      platformInterface,
    )
    commandServer.start()

    this.commandServer = commandServer

    return commandServer
  }

  fun registerLifecycleReceiver() {
    if (lifecycleReceiver != null) return
    val receiver = LifecycleReceiver()

    ContextCompat.registerReceiver(
      context,
      receiver,
      IntentFilter().apply {
        addAction(IntentAction.STOP_SERVICE)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
          addAction(PowerManager.ACTION_DEVICE_IDLE_MODE_CHANGED)
        }
      },
      ContextCompat.RECEIVER_NOT_EXPORTED,
    )

    lifecycleReceiver = receiver
  }

  fun unregisterLifecycleReceiver() {
    val receiver = lifecycleReceiver ?: return
    context.unregisterReceiver(receiver)
    lifecycleReceiver = null
  }

  private inline fun CommandServer.onMissingPermissions(
    action: (SingBoxServiceError) -> Unit,
  ) {
    when {
      needWIFIState() && !context.hasPermission(wifiPermission) ->
        action(SingBoxServiceError.RequestLocationPermission())
    }
  }

  private inner class SingBoxCommandServerHandler : CommandServerHandler {

    override fun getSystemProxyStatus(): SystemProxyStatus = SystemProxyStatus().apply {
      available = configurationRepository.isSystemProxyAvailable
      enabled = configurationRepository.isSystemProxyEnabled
    }

    override fun setSystemProxyEnabled(isEnabled: Boolean): Unit = serviceReload()

    override fun serviceReload() {
      val commandServer = commandServer ?: return
      scope.launch(dispatchers.default) {
        startOrReloadCore(
          commandServer = commandServer,
          isReloading = true,
        )
      }
    }

    override fun serviceStop() {
      scope.launch {
        commandServer?.let { commandServer -> stopCore(commandServer) }
      }
    }

    override fun writeDebugMessage(message: String) {
      Log.d(TAG, message)
    }
  }

  private inner class LifecycleReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
      when (intent.action) {

        IntentAction.STOP_SERVICE -> stopService.invoke()

        PowerManager.ACTION_DEVICE_IDLE_MODE_CHANGED -> {
          if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
          serviceUpdateIdleMode()
        }
      }
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun serviceUpdateIdleMode() {
      if (powerManager.isDeviceIdleMode) {
        commandServer?.pause()
      } else {
        commandServer?.wake()
      }
    }
  }

  companion object {

    private const val TAG = "SingBoxService"

    private val wifiPermission: String
      get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        Manifest.permission.ACCESS_BACKGROUND_LOCATION
      } else {
        Manifest.permission.ACCESS_FINE_LOCATION
      }
  }
}
