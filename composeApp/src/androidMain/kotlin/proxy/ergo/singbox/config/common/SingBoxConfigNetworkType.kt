@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network type enum.
 */
@Serializable
enum class SingBoxConfigNetworkType {

  @SerialName("wifi")
  WiFi,

  @SerialName("cellular")
  Cellular,

  @SerialName("ethernet")
  Ethernet,

  @SerialName("other")
  Other,
}
