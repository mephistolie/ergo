@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("urltest")
data class SingBoxConfigOutboundUrlTest(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("outbounds")
  val outbounds: List<String>,

  @SerialName("url")
  val url: String? = null,

  @SerialName("interval")
  val interval: String? = null,

  @SerialName("tolerance")
  val tolerance: Int? = null,

  @SerialName("idle_timeout")
  val idleTimeout: String? = null,

  @SerialName("interrupt_exist_connections")
  val interruptExistConnections: Boolean? = null,
) : SingBoxConfigOutbound
