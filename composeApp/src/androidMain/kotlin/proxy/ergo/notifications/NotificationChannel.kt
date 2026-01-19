package proxy.ergo.notifications

import android.app.NotificationManager
import ergo.composeapp.generated.resources.Res
import ergo.composeapp.generated.resources.notification_channel_platform_events_description
import ergo.composeapp.generated.resources.notification_channel_platform_events_name
import ergo.composeapp.generated.resources.notification_channel_platform_status_description
import ergo.composeapp.generated.resources.notification_channel_platform_status_name
import org.jetbrains.compose.resources.StringResource

sealed interface NotificationChannel {

  val id: String

  val nameRes: StringResource

  val descriptionRes: StringResource

  val importance: Int

  object PlatformStatus : NotificationChannel {

    override val id: String = "proxy.ergo.platform.status"

    override val nameRes: StringResource =
      Res.string.notification_channel_platform_status_name

    override val descriptionRes: StringResource =
      Res.string.notification_channel_platform_status_description

    override val importance: Int =
      NotificationManager.IMPORTANCE_LOW
  }

  object PlatformEvents : NotificationChannel {

    override val id: String = "proxy.ergo.platform.events"

    override val nameRes: StringResource =
      Res.string.notification_channel_platform_events_name

    override val descriptionRes: StringResource =
      Res.string.notification_channel_platform_events_description

    override val importance: Int =
      NotificationManager.IMPORTANCE_HIGH
  }

  companion object {

    val all: List<NotificationChannel> = listOf(PlatformStatus)
  }
}
