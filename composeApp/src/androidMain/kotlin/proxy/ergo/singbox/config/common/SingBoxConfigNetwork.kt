@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network type enum.
 */
@Serializable
enum class SingBoxConfigNetwork {

  @SerialName("tcp")
  Tcp,

  @SerialName("udp")
  Udp,
}
