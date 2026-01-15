@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("resolved")
data class SingBoxConfigDnsServerResolved(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("service")
  val service: String,

  @SerialName("accept_default_resolvers")
  val acceptDefaultResolvers: Boolean? = null,
) : SingBoxConfigDnsServer
