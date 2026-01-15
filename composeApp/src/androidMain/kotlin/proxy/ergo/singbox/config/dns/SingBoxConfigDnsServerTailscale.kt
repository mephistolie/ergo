@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("tailscale")
data class SingBoxConfigDnsServerTailscale(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("endpoint")
  val endpoint: String,

  @SerialName("accept_default_resolvers")
  val acceptDefaultResolvers: Boolean? = null,
) : SingBoxConfigDnsServer
