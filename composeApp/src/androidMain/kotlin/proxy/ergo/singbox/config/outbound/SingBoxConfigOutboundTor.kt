@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import proxy.ergo.singbox.config.common.SingBoxConfigDialFields
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType

@Serializable
@SerialName("tor")
data class SingBoxConfigOutboundTor(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("executable_path")
  val executablePath: String? = null,

  @SerialName("extra_args")
  val extraArgs: List<String>? = null,

  @SerialName("data_directory")
  val dataDirectory: String? = null,

  @SerialName("torrc")
  val torrc: Map<String, JsonElement>,

  @SerialName("detour")
  override val detour: String? = null,

  @SerialName("bind_interface")
  override val bindInterface: String? = null,

  @SerialName("inet4_bind_address")
  override val inet4BindAddress: String? = null,

  @SerialName("inet6_bind_address")
  override val inet6BindAddress: String? = null,

  @SerialName("bind_address_no_port")
  override val bindAddressNoPort: Boolean? = null,

  @SerialName("routing_mark")
  override val routingMark: Int? = null,

  @SerialName("reuse_addr")
  override val reuseAddr: Boolean? = null,

  @SerialName("netns")
  override val netns: String? = null,

  @SerialName("connect_timeout")
  override val connectTimeout: String? = null,

  @SerialName("tcp_fast_open")
  override val tcpFastOpen: Boolean? = null,

  @SerialName("tcp_multi_path")
  override val tcpMultiPath: Boolean? = null,

  @SerialName("disable_tcp_keep_alive")
  override val disableTcpKeepAlive: Boolean? = null,

  @SerialName("tcp_keep_alive")
  override val tcpKeepAlive: String? = null,

  @SerialName("tcp_keep_alive_interval")
  override val tcpKeepAliveInterval: String? = null,

  @SerialName("udp_fragment")
  override val udpFragment: Boolean? = null,

  @SerialName("domain_resolver")
  override val domainResolver: SingBoxConfigDomainResolver? = null,

  @SerialName("network_strategy")
  override val networkStrategy: SingBoxConfigNetworkStrategy? = null,

  @SerialName("network_type")
  override val networkType: List<SingBoxConfigNetworkType>? = null,

  @SerialName("fallback_network_type")
  override val fallbackNetworkType: List<SingBoxConfigNetworkType>? = null,

  @SerialName("fallback_delay")
  override val fallbackDelay: String? = null,
) : SingBoxConfigOutbound, SingBoxConfigDialFields
