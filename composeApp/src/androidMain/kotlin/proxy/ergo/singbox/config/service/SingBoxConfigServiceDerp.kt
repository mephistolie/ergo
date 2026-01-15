@file:Suppress("unused")

package proxy.ergo.singbox.config.service

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigDialFields
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigListenFields
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType
import proxy.ergo.singbox.config.common.SingBoxConfigTls

@Serializable
@SerialName("derp")
data class SingBoxConfigServiceDerp(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("listen")
  override val listen: String? = null,

  @SerialName("listen_port")
  override val listenPort: Int? = null,

  @SerialName("bind_interface")
  override val bindInterface: String? = null,

  @SerialName("routing_mark")
  override val routingMark: Int? = null,

  @SerialName("reuse_addr")
  override val reuseAddr: Boolean? = null,

  @SerialName("netns")
  override val netns: String? = null,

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

  @SerialName("udp_timeout")
  override val udpTimeout: String? = null,

  @SerialName("detour")
  override val detour: String? = null,

  @SerialName("tls")
  val tls: SingBoxConfigTls.Inbound? = null,

  @SerialName("config_path")
  val configPath: String? = null,

  @SerialName("verify_client_endpoint")
  val verifyClientEndpoint: List<String>? = null,

  @SerialName("verify_client_url")
  val verifyClientUrl: List<VerifyClientUrl>? = null,

  @SerialName("home")
  val home: String? = null,

  @SerialName("mesh_with")
  val meshWith: List<DerpServer>? = null,

  @SerialName("mesh_psk")
  val meshPsk: String? = null,

  @SerialName("mesh_psk_file")
  val meshPskFile: String? = null,

  @SerialName("stun")
  val stun: Stun? = null,
) : SingBoxConfigService, SingBoxConfigListenFields {

  @Serializable
  data class VerifyClientUrl(

    @SerialName("url")
    val url: String? = null,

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
  ) : SingBoxConfigDialFields

  @Serializable
  data class DerpServer(

    @SerialName("server")
    val server: String,

    @SerialName("port")
    val port: Int,

    @SerialName("host")
    val host: String? = null,

    @SerialName("tls")
    val tls: SingBoxConfigTls.Outbound? = null,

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
  ) : SingBoxConfigDialFields

  @Serializable
  data class Stun(

    @SerialName("enabled")
    val enabled: Boolean? = null,

    @SerialName("listen")
    override val listen: String,

    @SerialName("listen_port")
    override val listenPort: Int,

    @SerialName("bind_interface")
    override val bindInterface: String? = null,

    @SerialName("routing_mark")
    override val routingMark: Int? = null,

    @SerialName("reuse_addr")
    override val reuseAddr: Boolean? = null,
    @SerialName("netns")

    override val netns: String? = null,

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

    @SerialName("udp_timeout")
    override val udpTimeout: String? = null,

    @SerialName("detour")
    override val detour: String? = null,
  ) : SingBoxConfigListenFields
}
