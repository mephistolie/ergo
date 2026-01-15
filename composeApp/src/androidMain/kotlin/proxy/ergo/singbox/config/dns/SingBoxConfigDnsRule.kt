@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import proxy.ergo.singbox.config.common.SingBoxConfigClashMode
import proxy.ergo.singbox.config.common.SingBoxConfigNetwork
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType
import proxy.ergo.singbox.config.common.SingBoxConfigSniffProtocol
import proxy.ergo.singbox.config.common.SingBoxConfigStringOrInteger

/**
 * DNS rule configuration sealed interface.
 */
@Serializable(with = SingBoxConfigDnsRule.Serializer::class)
sealed interface SingBoxConfigDnsRule {

  val type: String?

  val action: SingBoxConfigDnsRuleAction?

  @Serializable
  data class Default(

    @SerialName("inbound")
    val inbound: List<String>? = null,

    @SerialName("ip_version")
    val ipVersion: Int? = null,

    @SerialName("query_type")
    val queryType: List<SingBoxConfigStringOrInteger>? = null,

    @SerialName("network")
    val network: SingBoxConfigNetwork? = null,

    @SerialName("auth_user")
    val authUser: List<String>? = null,

    @SerialName("protocol")
    val protocol: List<SingBoxConfigSniffProtocol>? = null,

    @SerialName("domain")
    val domain: List<String>? = null,

    @SerialName("domain_suffix")
    val domainSuffix: List<String>? = null,

    @SerialName("domain_keyword")
    val domainKeyword: List<String>? = null,

    @SerialName("domain_regex")
    val domainRegex: List<String>? = null,

    @SerialName("source_ip_cidr")
    val sourceIpCidr: List<String>? = null,

    @SerialName("source_ip_is_private")
    val sourceIpIsPrivate: Boolean? = null,

    @SerialName("ip_cidr")
    val ipCidr: List<String>? = null,

    @SerialName("ip_is_private")
    val ipIsPrivate: Boolean? = null,

    @SerialName("ip_accept_any")
    val ipAcceptAny: Boolean? = null,

    @SerialName("source_port")
    val sourcePort: List<Int>? = null,

    @SerialName("source_port_range")
    val sourcePortRange: List<String>? = null,

    @SerialName("port")
    val port: List<Int>? = null,

    @SerialName("port_range")
    val portRange: List<String>? = null,

    @SerialName("process_name")
    val processName: List<String>? = null,

    @SerialName("process_path")
    val processPath: List<String>? = null,

    @SerialName("process_path_regex")
    val processPathRegex: List<String>? = null,

    @SerialName("package_name")
    val packageName: List<String>? = null,

    @SerialName("user")
    val user: List<String>? = null,

    @SerialName("user_id")
    val userId: List<Int>? = null,

    @SerialName("clash_mode")
    val clashMode: SingBoxConfigClashMode? = null,

    @SerialName("network_type")
    val networkType: List<SingBoxConfigNetworkType>? = null,

    @SerialName("network_is_expensive")
    val networkIsExpensive: Boolean? = null,

    @SerialName("network_is_constrained")
    val networkIsConstrained: Boolean? = null,

    @SerialName("network_interface_address")
    val networkInterfaceAddress:
      Map<SingBoxConfigNetworkType, List<String>>? = null,

    @SerialName("default_interface_address")
    val defaultInterfaceAddress: List<String>? = null,

    @SerialName("wifi_ssid")
    val wiFiSsid: List<String>? = null,

    @SerialName("wifi_bssid")
    val wifiBssid: List<String>? = null,

    @SerialName("rule_set")
    val ruleSet: List<String>? = null,

    @SerialName("rule_set_ip_cidr_match_source")
    val ruleSetIpCidrMatchSource: Boolean? = null,

    @SerialName("rule_set_ip_cidr_accept_empty")
    val ruleSetIpCidrAcceptEmpty: Boolean? = null,

    @SerialName("invert")
    val invert: Boolean? = null,

    @SerialName("action")
    override val action: SingBoxConfigDnsRuleAction? = null,
  ) : SingBoxConfigDnsRule {

    override val type: String? = null
  }

  @Serializable
  @SerialName(Logical.TYPE)
  data class Logical(

    @SerialName("mode")
    val mode: Mode,

    @SerialName("rules")
    val rules: List<SingBoxConfigDnsRule>,

    @SerialName("action")
    override val action: SingBoxConfigDnsRuleAction? = null,
  ) : SingBoxConfigDnsRule {

    override val type: String = TYPE

    @Serializable
    enum class Mode {

      @SerialName("and")
      And,

      @SerialName("or")
      Or,
    }

    companion object {
      const val TYPE = "logical"
    }
  }

  private object Serializer : JsonContentPolymorphicSerializer<SingBoxConfigDnsRule>(
    baseClass = SingBoxConfigDnsRule::class,
  ) {
    override fun selectDeserializer(
      element: JsonElement,
    ): DeserializationStrategy<SingBoxConfigDnsRule> {
      return when (element.jsonObject["type"]?.jsonPrimitive?.content) {
        Logical.TYPE -> Logical.serializer()
        else -> Default.serializer()
      }
    }
  }
}
