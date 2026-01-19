package proxy.ergo.singbox.data.models

sealed class SingBoxServiceError(
  message: String? = null,
  cause: Throwable? = null,
) : Throwable(
  message = message,
  cause = cause,
) {

  class RequestVpnPermission(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class RequestNotificationPermission(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class RequestLocationPermission(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class EmptyConfiguration(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class StartCommandServer(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class CreateService(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )

  class StartService(
    message: String? = null,
    cause: Throwable? = null,
  ) : SingBoxServiceError(
    message = message,
    cause = cause,
  )
}
