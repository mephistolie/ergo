package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigRejectMethod {

  @SerialName("default")
  Default,


  @SerialName("drop")
  Drop,
}
