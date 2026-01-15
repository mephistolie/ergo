@file:Suppress("unused")

package proxy.ergo.singbox.config.route

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType

/**
 * Route configuration for sing-box.
 */
@Serializable
data class SingBoxConfigRoute(

  @SerialName("rules")
  val rules: List<SingBoxConfigRouteRule>? = null,

  @SerialName("rule_set")
  val ruleSet: List<SingBoxConfigRuleSet>? = null,

  @SerialName("final")
  val final: String? = null,

  @SerialName("auto_detect_interface")
  val autoDetectInterface: Boolean? = null,

  @SerialName("override_android_vpn")
  val overrideAndroidVpn: Boolean? = null,

  @SerialName("default_interface")
  val defaultInterface: String? = null,

  @SerialName("default_mark")
  val defaultMark: Int? = null,

  @SerialName("default_domain_resolver")
  val defaultDomainResolver: SingBoxConfigDomainResolver? = null,

  @SerialName("default_network_strategy")
  val defaultNetworkStrategy: SingBoxConfigNetworkStrategy? = null,

  @SerialName("default_network_type")
  val defaultNetworkType: List<SingBoxConfigNetworkType>? = null,

  @SerialName("default_fallback_network_type")
  val defaultFallbackNetworkType: List<SingBoxConfigNetworkType>? = null,

  @SerialName("default_fallback_delay")
  val defaultFallbackDelay: String? = null,
)
