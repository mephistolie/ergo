@file:Suppress("unused")

package proxy.ergo.singbox.config.route

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator
import proxy.ergo.singbox.config.common.SingBoxConfigDomainStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigRejectMethod

@Serializable
@JsonClassDiscriminator("action")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigRuleAction {


  sealed interface Final : SingBoxConfigRuleAction

  @Serializable
  @SerialName("route")
  data class Route(

    @SerialName("outbound")
    val server: String,
  ) : Final

  @Serializable
  @SerialName("bypass")
  data class Bypass(

    @SerialName("outbound")
    val server: String,
  ) : Final

  @Serializable
  @SerialName("reject")
  data class Reject(

    @SerialName("method")
    val method: SingBoxConfigRejectMethod,

    @SerialName("no_drop")
    val noDrop: Boolean? = null,
  ) : Final

  @Serializable
  @SerialName("hijack-dns")
  data object HijackDns : Final

  sealed interface NonFinal : SingBoxConfigRuleAction

  @Serializable
  @SerialName("route-options")
  data class RouteOptions(

    @SerialName("override_address")
    val overrideAddress: String? = null,

    @SerialName("override_port")
    val overridePort: Int? = null,

    @SerialName("network_strategy")
    val networkStrategy: SingBoxConfigNetworkStrategy? = null,

    @SerialName("fallback_delay")
    val fallbackDelay: String? = null,

    @SerialName("udp_disable_domain_unmapping")
    val udpDisableDomainUnmapping: Boolean? = null,

    @SerialName("udp_connect")
    val udpConnect: Boolean? = null,

    @SerialName("udp_timeout")
    val udpTimeout: String? = null,

    @SerialName("tls_fragment")
    val tlsFragment: Boolean? = null,

    @SerialName("tls_fragment_fallback_delay")
    val tlsFragmentFallbackDelay: String? = null,

    @SerialName("tls_record_fragment")
    val tlsRecordFragment: String? = null,
  ) : NonFinal

  @Serializable
  @SerialName("sniff")
  data class Sniff(

    @SerialName("sniffer")
    val sniffer: List<String>? = null,

    @SerialName("timeout")
    val timeout: String? = null,
  ) : NonFinal

  @Serializable
  @SerialName("resolve")
  data class Resolve(

    @SerialName("outbound")
    val server: String,

    @SerialName("strategy")
    val strategy: SingBoxConfigDomainStrategy? = null,

    @SerialName("disable_cache")
    val disableCache: Boolean? = null,

    @SerialName("rewrite_ttl")
    val rewriteTtl: String? = null,

    @SerialName("client_subnet")
    val clientSubnet: String? = null,
  ) : NonFinal
}
