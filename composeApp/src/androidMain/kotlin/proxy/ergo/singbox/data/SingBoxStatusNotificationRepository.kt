package proxy.ergo.singbox.data

import android.app.Notification
import androidx.core.app.NotificationCompat
import proxy.ergo.notifications.NotificationController

class SingBoxStatusNotificationRepository(
  private val notificationController: NotificationController,
) {

  private val notificationBuilder by lazy {
    notificationController.createPlatformStatusNotificationBuilder()
  }

  fun configureNotification(update: NotificationCompat.Builder.() -> Unit): Notification {
    notificationBuilder.update()
    return notificationBuilder.build()
  }
}
