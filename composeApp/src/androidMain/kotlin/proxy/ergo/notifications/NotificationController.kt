package proxy.ergo.notifications

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import ergo.composeapp.generated.resources.Res
import ergo.composeapp.generated.resources.stop
import io.nekohasekai.libbox.Notification
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString
import proxy.ergo.MainActivity
import proxy.ergo.R
import proxy.ergo.utils.IntentAction

class NotificationController(
  private val context: Context,
  private val notificationManager: NotificationManager,
) {

  fun createPlatformStatusNotificationBuilder(): NotificationCompat.Builder {
    val openActivityIntent = Intent(context, MainActivity::class.java)
      .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      .addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
    val openActivityPendingIntent = PendingIntent.getActivity(
      context,
      0,
      openActivityIntent,
      platformStatusPendingIntentFlags,
    )

    return NotificationCompat.Builder(
      context,
      NotificationChannel.PlatformStatus.id,
    )
      .setContentTitle("Ergo")
      .setOnlyAlertOnce(true)
      .setShowWhen(false)
      .setOngoing(true)
      .setSmallIcon(R.drawable.ic_menu)
      .setCategory(NotificationCompat.CATEGORY_SERVICE)
      .setContentIntent(openActivityPendingIntent)
      .setPriority(NotificationCompat.PRIORITY_LOW)
      .apply {
        val stopServiceAction = createClosePlatformServiceAction()
        addAction(stopServiceAction)
      }
  }

  private fun createClosePlatformServiceAction(): NotificationCompat.Action {
    val intent = Intent(IntentAction.STOP_SERVICE).setPackage(context.packageName)
    val pendingIntent = PendingIntent.getBroadcast(
      context,
      0,
      intent,
      platformStatusPendingIntentFlags,
    )

    return NotificationCompat.Action.Builder(
      0,
      runBlocking { getString(Res.string.stop) },
      pendingIntent,
    ).build()
  }

  fun sendSingBoxNotification(params: Notification) {
    val notification = NotificationCompat.Builder(
      context,
      NotificationChannel.PlatformEvents.id,
    ).apply {
      setContentTitle(params.title)
      setContentText(params.body)
      setCategory(NotificationCompat.CATEGORY_EVENT)
      setPriority(NotificationCompat.PRIORITY_HIGH).setAutoCancel(true)
      setSmallIcon(R.drawable.ic_menu)
      setOnlyAlertOnce(true)
      setShowWhen(false)

      if (params.subtitle.isNotBlank()) {
        setContentInfo(params.subtitle)
      }
    }.build()

    notificationManager.notify(params.typeID, notification)
  }

  private companion object {

    private val platformStatusPendingIntentFlags =
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        PendingIntent.FLAG_IMMUTABLE
      } else {
        0
      }
  }
}
