package proxy.ergo.singbox.service

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import io.nekohasekai.libbox.PlatformInterface
import io.nekohasekai.libbox.TunOptions
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import org.koin.core.component.KoinScopeComponent
import org.koin.core.component.createScope
import org.koin.core.component.get
import org.koin.core.parameter.parametersOf
import org.koin.core.scope.Scope
import proxy.ergo.coroutines.AppDispatchers
import proxy.ergo.singbox.SingBoxPlatformInterface
import proxy.ergo.singbox.SingBoxCoordinator

class SingBoxServiceVpn : VpnService(), KoinScopeComponent {

  override val scope: Scope by lazy { createScope(this) }

  private val dispatchers: AppDispatchers by lazy { get() }

  private val coroutineScope: CoroutineScope by lazy {
    CoroutineScope(SupervisorJob() + dispatchers.mainImmediate)
  }

  private val singBoxCoordinator: SingBoxCoordinator by lazy {
    SingBoxCoordinator(
      platformInterface = TunSupportingPlatformInterface(
        platformInterface = scope.get(),
        tunConfigurator = scope.get(),
      ),
      statusRepository = get(),
      configurationRepository = get(),
      foregroundDelegate = scope.get { parametersOf(this@SingBoxServiceVpn) },
      statusTracker = scope.get(),
      settingsRepository = get(),

      dispatchers = dispatchers,
      scope = coroutineScope,

      context = get(),
      powerManager = get(),

      stopService = ::stopSelf,
    )
  }

  private var fileDescriptor: ParcelFileDescriptor? = null

  override fun onStartCommand(
    intent: Intent?,
    flags: Int,
    startId: Int,
  ): Int {
    singBoxCoordinator.createAndStart()
    return START_NOT_STICKY
  }

  override fun onDestroy() {
    singBoxCoordinator.stop()
    coroutineScope.cancel()
  }

  private inner class TunSupportingPlatformInterface(
    private val platformInterface: SingBoxPlatformInterface,
    private val tunConfigurator: SingBoxServiceTunConfigurator,
  ) : PlatformInterface by platformInterface {

    override fun autoDetectInterfaceControl(fd: Int) {
      protect(fd)
    }

    override fun openTun(options: TunOptions): Int = with(tunConfigurator) {
      if (prepare(this@SingBoxServiceVpn) != null) {
        error("Missing VPN permission")
      }

      val fileDescriptor = Builder().openTun(options) ?: error("Unable to open tun")
      this@SingBoxServiceVpn.fileDescriptor = fileDescriptor
      return fileDescriptor.fd
    }
  }
}
