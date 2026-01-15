@file:Suppress("unused")

package proxy.ergo.singbox.config

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.dns.SingBoxConfigDns
import proxy.ergo.singbox.config.experimental.SingBoxConfigExperimental
import proxy.ergo.singbox.config.inbound.SingBoxConfigInbound
import proxy.ergo.singbox.config.outbound.SingBoxConfigOutbound
import proxy.ergo.singbox.config.route.SingBoxConfigRoute
import proxy.ergo.singbox.config.service.SingBoxConfigService

/**
 * Root configuration for sing-box.
 */
@Serializable
data class SingBoxConfig(

  @SerialName("log")
  val log: SingBoxConfigLog? = null,

  @SerialName("dns")
  val dns: SingBoxConfigDns? = null,

  @SerialName("ntp")
  val ntp: SingBoxConfigNtp? = null,

  @SerialName("certificate")
  val certificate: SingBoxConfigCertificate? = null,

  @SerialName("endpoints")
  val endpoints: List<SingBoxConfigEndpoint>? = null,

  @SerialName("inbounds")
  val inbounds: List<SingBoxConfigInbound>? = null,

  @SerialName("outbounds")
  val outbounds: List<SingBoxConfigOutbound>? = null,

  @SerialName("route")
  val route: SingBoxConfigRoute? = null,

  @SerialName("services")
  val services: List<SingBoxConfigService>? = null,

  @SerialName("experimental")
  val experimental: SingBoxConfigExperimental? = null,
)
