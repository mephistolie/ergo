package proxy.ergo.notifications

import android.app.NotificationManager
import android.app.NotificationChannel as AndroidNotificationChannel
import android.os.Build
import androidx.annotation.RequiresApi
import org.jetbrains.compose.resources.getString

class NotificationChannelController(
  val notificationManager: NotificationManager,
) {

  suspend fun createChannels() {
    NotificationChannel.all.forEach { channel -> createChannel(channel) }
  }

  private suspend fun createChannel(channel: NotificationChannel) {
    val androidChannel = AndroidNotificationChannel(
      channel.id,
      getString(channel.nameRes),
      channel.importance,
    ).apply {
      description = getString(channel.descriptionRes)
    }

    notificationManager.createNotificationChannel(androidChannel)
  }

  @RequiresApi(Build.VERSION_CODES.O)
  fun isChannelEnabled(channel: NotificationChannel): Boolean {
    val androidChannel = notificationManager.getNotificationChannel(channel.id)
    return androidChannel?.importance != NotificationManager.IMPORTANCE_NONE
  }
}
