@file:Suppress("unused")

package proxy.ergo.singbox.config

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator
import proxy.ergo.singbox.config.common.SingBoxConfigDialFields
import proxy.ergo.singbox.config.common.SingBoxConfigDomainResolver
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkStrategy
import proxy.ergo.singbox.config.common.SingBoxConfigNetworkType

/**
 * Endpoint configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigEndpoint {

  val tag: String?

  @Serializable
  @SerialName("wireguard")
  data class WireGuard(

    @SerialName("tag")
    override val tag: String? = null,

    @SerialName("system")
    val system: Boolean? = null,

    @SerialName("name")
    val name: String? = null,

    @SerialName("mtu")
    val mtu: Int? = null,

    @SerialName("address")
    val address: List<String>? = null,

    @SerialName("private_key")
    val privateKey: String? = null,

    @SerialName("listen_port")
    val listenPort: Int? = null,

    @SerialName("peers")
    val peers: List<Peer>? = null,

    @SerialName("udp_timeout")
    val udpTimeout: String? = null,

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
  ) : SingBoxConfigEndpoint, SingBoxConfigDialFields {

    @Serializable
    data class Peer(

      @SerialName("address")
      val address: String? = null,

      @SerialName("port")
      val port: Int? = null,

      @SerialName("public_key")
      val publicKey: String? = null,

      @SerialName("pre_shared_key")
      val preSharedKey: String? = null,

      @SerialName("allowed_ips")
      val allowedIps: List<String>? = null,

      @SerialName("persistent_keepalive_interval")
      val persistentKeepaliveInterval: Int? = null,

      @SerialName("reserved")
      val reserved: List<Int>? = null,
    )
  }

  @Serializable
  @SerialName("tailscale")
  data class Tailscale(

    @SerialName("tag")
    override val tag: String? = null,

    @SerialName("state_directory")
    val stateDirectory: String? = null,

    @SerialName("auth_key")
    val authKey: String? = null,

    @SerialName("control_url")
    val controlUrl: String? = null,

    @SerialName("ephemeral")
    val ephemeral: Boolean? = null,

    @SerialName("hostname")
    val hostname: String? = null,

    @SerialName("accept_routes")
    val acceptRoutes: Boolean? = null,

    @SerialName("exit_node")
    val exitNode: String? = null,

    @SerialName("exit_node_allow_lan_access")
    val exitNodeAllowLanAccess: Boolean? = null,

    @SerialName("advertise_routes")
    val advertiseRoutes: List<String>? = null,

    @SerialName("advertise_exit_node")
    val advertiseExitNode: Boolean? = null,

    @SerialName("relay_server_port")
    val relayServerPort: Int? = null,

    @SerialName("relay_server_static_endpoints")
    val relayServerStaticEndpoints: List<String>? = null,

    @SerialName("system_interface")
    val systemInterface: Boolean? = null,

    @SerialName("system_interface_name")
    val systemInterfaceName: String? = null,

    @SerialName("system_interface_mtu")
    val systemInterfaceMtu: Int? = null,

    @SerialName("udp_timeout")
    val udpTimeout: String? = null,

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
  ) : SingBoxConfigEndpoint, SingBoxConfigDialFields
}
