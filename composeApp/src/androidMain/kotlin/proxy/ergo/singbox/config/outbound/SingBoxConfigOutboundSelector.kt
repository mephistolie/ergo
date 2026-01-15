@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("selector")
data class SingBoxConfigOutboundSelector(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("outbounds")
  val outbounds: List<String>,

  @SerialName("default")
  val default: String? = null,

  @SerialName("interrupt_exist_connections")
  val interruptExistConnections: Boolean? = null,
) : SingBoxConfigOutbound
