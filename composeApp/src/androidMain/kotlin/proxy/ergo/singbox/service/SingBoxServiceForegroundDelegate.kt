package proxy.ergo.singbox.service

import android.app.Service
import android.content.pm.ServiceInfo
import androidx.core.app.ServiceCompat
import kotlinx.coroutines.withContext
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.getString
import proxy.ergo.coroutines.AppDispatchers
import proxy.ergo.notifications.NotificationId
import proxy.ergo.singbox.data.SingBoxStatusNotificationRepository

class SingBoxServiceForegroundDelegate(
  private val service: Service,
  private val statusNotificationRepository: SingBoxStatusNotificationRepository,
  private val dispatchers: AppDispatchers,
) {

  suspend fun ensureForeground(
    notificationTextId: StringResource,
  ) = withContext(dispatchers.mainImmediate) {
    val notificationText = getString(notificationTextId)
    val statusNotification = statusNotificationRepository.configureNotification {
      setContentTitle("Ergo")
      setContentText(notificationText)
    }

    ServiceCompat.startForeground(
      service,
      NotificationId.PLATFORM_STATUS,
      statusNotification,
      ServiceInfo.FOREGROUND_SERVICE_TYPE_SYSTEM_EXEMPTED,
    )
  }

  suspend fun stopForeground() = withContext(dispatchers.mainImmediate) {
    ServiceCompat.stopForeground(
      service,
      ServiceCompat.STOP_FOREGROUND_REMOVE,
    )
  }
}
