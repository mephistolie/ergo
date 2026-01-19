package proxy.ergo.singbox

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import io.nekohasekai.libbox.Libbox
import proxy.ergo.notifications.NotificationId
import proxy.ergo.singbox.commands.client.SingBoxCommand
import proxy.ergo.singbox.commands.client.SingBoxCommandClient
import proxy.ergo.singbox.commands.client.SingBoxCommandHandler
import proxy.ergo.singbox.models.SingBoxStatus
import proxy.ergo.singbox.data.SingBoxStatusNotificationRepository

class SingBoxStatusTracker(
  private val statusNotificationRepository: SingBoxStatusNotificationRepository,
  private val notificationManager: NotificationManager,
  private val context: Context,
) {

  private val commandClient: SingBoxCommandClient by lazy {
    SingBoxCommandClient(
      observedCommands = listOf(SingBoxCommand.Status),
      handler = NotificationSpeedHandler(),
    )
  }

  private var receiver: NotificationBroadcastReceiver? = null

  fun startTracking() {
    if (!areNotificationsEnabled()) return

    receiver?.let(context::unregisterReceiver)
    val receiver = NotificationBroadcastReceiver()
    this.receiver = receiver

    commandClient.connect()
    context.registerReceiver(
      receiver,
      IntentFilter().apply {
        addAction(Intent.ACTION_SCREEN_ON)
        addAction(Intent.ACTION_SCREEN_OFF)
      },
    )
  }

  fun stopTracking() {
    commandClient.disconnect()

    receiver?.let(context::unregisterReceiver)
    receiver = null
  }

  private fun areNotificationsEnabled(): Boolean = when {
    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ->
      notificationManager.areNotificationsEnabled()

    else -> true
  }

  private inner class NotificationSpeedHandler : SingBoxCommandHandler {

    override fun updateStatus(status: SingBoxStatus) {
      val speedInfo = Libbox.formatBytes(status.uplink) + "/s ↑\t" +
          Libbox.formatBytes(status.downlink) + "/s ↓"

      val statusNotification = statusNotificationRepository.configureNotification {
        setContentText(speedInfo)
      }

      notificationManager.notify(NotificationId.PLATFORM_STATUS, statusNotification)
    }
  }

  private inner class NotificationBroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
      when (intent.action) {
        Intent.ACTION_SCREEN_ON -> {
          commandClient.connect()
        }

        Intent.ACTION_SCREEN_OFF -> {
          commandClient.disconnect()
        }
      }
    }
  }
}
