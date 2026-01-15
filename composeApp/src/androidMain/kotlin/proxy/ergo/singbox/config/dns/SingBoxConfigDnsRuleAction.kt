@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator
import proxy.ergo.singbox.config.common.SingBoxConfigDomainStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigRejectMethod

@Serializable
@JsonClassDiscriminator("action")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigDnsRuleAction {

  @Serializable
  @SerialName("route")
  data class Route(

    @SerialName("server")
    val server: String,

    @SerialName("strategy")
    val strategy: SingBoxConfigDomainStrategy? = null,

    @SerialName("disable_cache")
    val disableCache: Boolean? = null,

    @SerialName("rewrite_ttl")
    val rewriteTtl: String? = null,

    @SerialName("client_subnet")
    val clientSubnet: String? = null,
  ) : SingBoxConfigDnsRuleAction

  @Serializable
  @SerialName("route-options")
  data class RouteOptions(

    @SerialName("disable_cache")
    val disableCache: Boolean? = null,

    @SerialName("rewrite_ttl")
    val rewriteTtl: String? = null,

    @SerialName("client_subnet")
    val clientSubnet: String? = null,
  ) : SingBoxConfigDnsRuleAction

  @Serializable
  @SerialName("reject")
  data class Reject(

    @SerialName("method")
    val method: SingBoxConfigRejectMethod? = null,

    @SerialName("no_drop")
    val noDrop: Boolean? = null,
  ) : SingBoxConfigDnsRuleAction

  @Serializable
  @SerialName("predefined")
  data class Predefined(

    @SerialName("rcode")
    val rCode: RCode? = null,

    @SerialName("answer")
    val answer: List<String>? = null,

    @SerialName("ns")
    val ns: List<String>? = null,

    @SerialName("extra")
    val extra: List<String>? = null,
  ) : SingBoxConfigDnsRuleAction {

    @Serializable
    enum class RCode {

      @SerialName("NOERROR")
      NoError,

      @SerialName("FORMERR")
      FormErr,

      @SerialName("SERVFAIL")
      ServFail,

      @SerialName("NXDOMAIN")
      NXDomain,

      @SerialName("NOTIMP")
      NotImp,

      @SerialName("REFUSED")
      Refused,
    }
  }
}
