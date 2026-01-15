@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigDialFields
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigMultiplex
import proxy.ergo.singbox.config.common.SingBoxConfigNetwork
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType
import proxy.ergo.singbox.config.common.SingBoxConfigPacketEncoding
import proxy.ergo.singbox.config.common.SingBoxConfigTls
import proxy.ergo.singbox.config.common.SingBoxConfigV2RayTransport

@Serializable
@SerialName("vmess")
data class SingBoxConfigOutboundVmess(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("server")
  val server: String,

  @SerialName("server_port")
  val serverPort: Int,

  @SerialName("uuid")
  val uuid: String,

  @SerialName("security")
  val security: Security? = null,

  @SerialName("alter_id")
  val alterId: Int? = null,

  @SerialName("global_padding")
  val globalPadding: Boolean? = null,

  @SerialName("authenticated_length")
  val authenticatedLength: Boolean? = null,

  @SerialName("network")
  val network: SingBoxConfigNetwork? = null,

  @SerialName("tls")
  val tls: SingBoxConfigTls.Outbound? = null,

  @SerialName("packet_encoding")
  val packetEncoding: SingBoxConfigPacketEncoding? = null,

  @SerialName("transport")
  val transport: SingBoxConfigV2RayTransport? = null,

  @SerialName("multiplex")
  val multiplex: SingBoxConfigMultiplex.Outbound? = null,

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
  enum class Security {

    @SerialName("auto")
    Auto,

    @SerialName("none")
    None,

    @SerialName("zero")
    Zero,

    @SerialName("aes-128-gcm")
    Aes128Gcm,

    @SerialName("chacha20-poly1305")
    ChaCha20Poly1305,
  }
}
