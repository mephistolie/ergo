@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigDialFields
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType
import proxy.ergo.singbox.config.common.SingBoxConfigTls
import proxy.ergo.singbox.config.common.SingBoxConfigUdpOverTcp

@Serializable
@SerialName("naive")
data class SingBoxConfigOutboundNaive(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("server")
  val server: String,

  @SerialName("server_port")
  val serverPort: Int,

  @SerialName("username")
  val username: String? = null,

  @SerialName("password")
  val password: String? = null,

  @SerialName("insecure_concurrency")
  val insecureConcurrency: Int? = null,

  @SerialName("extra_headers")
  val extraHeaders: Map<String, String>? = null,

  @SerialName("udp_over_tcp")
  val udpOverTcp: SingBoxConfigUdpOverTcp? = null,

  @SerialName("quic")
  val quic: Boolean? = null,

  @SerialName("quic_congestion_control")
  val quicCongestionControl: QuicCongestionControl? = null,

  @SerialName("tls")
  val tls: SingBoxConfigTls.Outbound,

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
) : SingBoxConfigOutbound, SingBoxConfigDialFields {

  @Serializable
  enum class QuicCongestionControl {

    @SerialName("bbr")
    Bbr,

    @SerialName("bbr2")
    Bbr2,

    @SerialName("cubic")
    Cubic,

    @SerialName("reno")
    Reno,
  }
}
