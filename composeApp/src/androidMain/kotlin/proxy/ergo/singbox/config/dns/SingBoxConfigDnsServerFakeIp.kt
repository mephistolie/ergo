@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("fakeip")
data class SingBoxConfigDnsServerFakeIp(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("inet4_range")
  val inet4Range: String? = null,

  @SerialName("inet6_range")
  val inet6Range: String? = null,
) : SingBoxConfigDnsServer
