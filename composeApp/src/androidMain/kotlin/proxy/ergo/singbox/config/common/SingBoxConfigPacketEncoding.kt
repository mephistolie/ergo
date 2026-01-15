@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigPacketEncoding {

  @SerialName("packetaddr")
  Packetaddr,

  @SerialName("xudp")
  Xudp,
}
