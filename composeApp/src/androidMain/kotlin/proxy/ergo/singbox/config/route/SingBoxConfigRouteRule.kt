@file:Suppress("unused")

package proxy.ergo.singbox.config.route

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
import proxy.ergo.singbox.config.common.SingBoxConfigSniffClient
import proxy.ergo.singbox.config.common.SingBoxConfigSniffProtocol

/**
 * Route rule configuration sealed interface.
 */
@Serializable(with = SingBoxConfigRouteRule.Serializer::class)
sealed interface SingBoxConfigRouteRule {

  val type: String?

  val action: SingBoxConfigRuleAction?

  @Serializable
  data class Default(

    @SerialName("inbound")
    val inbound: List<String>? = null,

    @SerialName("ip_version")
    val ipVersion: Ip? = null,

    @SerialName("network")
    val network: List<SingBoxConfigNetwork>? = null,

    @SerialName("auth_user")
    val authUser: List<String>? = null,

    @SerialName("protocol")
    val protocol: List<SingBoxConfigSniffProtocol>? = null,

    @SerialName("client")
    val client: List<SingBoxConfigSniffClient>? = null,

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

    @SerialName("interface_address")
    val interfaceAddress: Map<String, List<String>>? = null,

    @SerialName("network_interface_address")
    val networkInterfaceAddress: Map<SingBoxConfigNetworkType, List<String>>? = null,

    @SerialName("default_interface_address")
    val defaultInterfaceAddress: List<String>? = null,

    @SerialName("wifi_ssid")
    val wifiSsid: List<String>? = null,

    @SerialName("wifi_bssid")
    val wifiBssid: List<String>? = null,

    @SerialName("preferred_by")
    val preferredBy: List<EndpointType>? = null,

    @SerialName("rule_set")
    val ruleSet: List<String>? = null,

    @SerialName("rule_set_ip_cidr_match_source")
    val ruleSetIpCidrMatchSource: Boolean? = null,

    @SerialName("invert")
    val invert: Boolean? = null,

    @SerialName("action")
    override val action: SingBoxConfigRuleAction? = null,
  ) : SingBoxConfigRouteRule {

    override val type: String? = null

    @Serializable
    enum class Ip {

      @SerialName("4")
      V4,

      @SerialName("6")
      V6
    }

    @Serializable
    enum class EndpointType {

      @SerialName("tailscale")
      Tailscale,

      @SerialName("wireguard")
      WireGuard,
    }
  }

  @Serializable
  @SerialName(Logical.TYPE)
  data class Logical(

    @SerialName("mode")
    val mode: LogicalMode,

    @SerialName("rules")
    val rules: List<SingBoxConfigRouteRule>,

    @SerialName("invert")
    val invert: Boolean? = null,

    @SerialName("action")
    override val action: SingBoxConfigRuleAction? = null,
  ) : SingBoxConfigRouteRule {

    @SerialName("type")
    override val type: String = TYPE

    companion object {

      const val TYPE = "logical"
    }

    @Serializable
    enum class LogicalMode {

      @SerialName("and")
      And,

      @SerialName("or")
      Or,
    }
  }

  private object Serializer : JsonContentPolymorphicSerializer<SingBoxConfigRouteRule>(
    baseClass = SingBoxConfigRouteRule::class,
  ) {

    override fun selectDeserializer(
      element: JsonElement,
    ): DeserializationStrategy<SingBoxConfigRouteRule> {
      return when (element.jsonObject["type"]?.jsonPrimitive?.content) {
        Logical.TYPE -> Logical.serializer()
        else -> Default.serializer()
      }
    }
  }
}
