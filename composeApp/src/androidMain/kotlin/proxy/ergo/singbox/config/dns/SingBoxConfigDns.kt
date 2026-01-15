@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigDomainStrategy

/**
 * DNS configuration for sing-box.
 */
@Serializable
data class SingBoxConfigDns(

  @SerialName("servers")
  val servers: List<SingBoxConfigDnsServer>? = null,

  @SerialName("rules")
  val rules: List<SingBoxConfigDnsRule>? = null,

  @SerialName("final")
  val final: String? = null,

  @SerialName("strategy")
  val strategy: SingBoxConfigDomainStrategy? = null,

  @SerialName("disable_cache")
  val disableCache: Boolean? = null,

  @SerialName("disable_expire")
  val disableExpire: Boolean? = null,

  @SerialName("independent_cache")
  val independentCache: Boolean? = null,

  @SerialName("cache_capacity")
  val cacheCapacity: Int? = null,

  @SerialName("reverse_mapping")
  val reverseMapping: Boolean? = null,

  @SerialName("client_subnet")
  val clientSubnet: String? = null,
)
