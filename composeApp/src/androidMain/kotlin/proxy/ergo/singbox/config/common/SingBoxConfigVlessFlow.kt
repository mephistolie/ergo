@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigVlessFlow {

  @SerialName("xtls-rprx-vision")
  XTlsRprxVision,
}
