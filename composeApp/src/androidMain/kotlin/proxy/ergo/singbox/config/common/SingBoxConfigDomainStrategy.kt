@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigDomainStrategy {

  @SerialName("prefer_ipv4")
  PreferIpv4,

  @SerialName("prefer_ipv6")
  PreferIpv6,

  @SerialName("ipv4_only")
  Ipv4Only,

  @SerialName("ipv6_only")
  Ipv6Only,
}
