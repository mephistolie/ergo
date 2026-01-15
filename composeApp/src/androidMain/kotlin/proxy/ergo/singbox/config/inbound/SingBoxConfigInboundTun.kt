@file:Suppress("unused")

package proxy.ergo.singbox.config.inbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigListenFields

@Serializable
@SerialName("tun")
data class SingBoxConfigInboundTun(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("interface_name")
  val interfaceName: String? = null,

  @SerialName("address")
  val address: List<String>? = null,

  @SerialName("mtu")
  val mtu: Int? = null,

  @SerialName("auto_route")
  val autoRoute: Boolean? = null,

  @SerialName("iproute2_table_index")
  val iproute2TableIndex: Int? = null,

  @SerialName("iproute2_rule_index")
  val iproute2RuleIndex: Int? = null,

  @SerialName("auto_redirect")
  val autoRedirect: Boolean? = null,

  @SerialName("auto_redirect_input_mark")
  val autoRedirectInputMark: String? = null,

  @SerialName("auto_redirect_output_mark")
  val autoRedirectOutputMark: String? = null,

  @SerialName("auto_redirect_reset_mark")
  val autoRedirectResetMark: String? = null,

  @SerialName("auto_redirect_nfqueue")
  val autoRedirectNfqueue: Int? = null,

  @SerialName("exclude_mptcp")
  val excludeMptcp: Boolean? = null,

  @SerialName("loopback_address")
  val loopbackAddress: List<String>? = null,

  @SerialName("strict_route")
  val strictRoute: Boolean? = null,

  @SerialName("route_address")
  val routeAddress: List<String>? = null,

  @SerialName("route_exclude_address")
  val routeExcludeAddress: List<String>? = null,

  @SerialName("route_address_set")
  val routeAddressSet: List<String>? = null,

  @SerialName("route_exclude_address_set")
  val routeExcludeAddressSet: List<String>? = null,

  @SerialName("endpoint_independent_nat")
  val endpointIndependentNat: Boolean? = null,

  @SerialName("stack")
  val stack: Stack? = null,

  @SerialName("include_interface")
  val includeInterface: List<String>? = null,

  @SerialName("exclude_interface")
  val excludeInterface: List<String>? = null,

  @SerialName("include_uid")
  val includeUid: List<Int>? = null,

  @SerialName("include_uid_range")
  val includeUidRange: List<String>? = null,

  @SerialName("exclude_uid")
  val excludeUid: List<Int>? = null,

  @SerialName("exclude_uid_range")
  val excludeUidRange: List<String>? = null,

  @SerialName("include_android_user")
  val includeAndroidUser: List<Int>? = null,

  @SerialName("include_package")
  val includePackage: List<String>? = null,

  @SerialName("exclude_package")
  val excludePackage: List<String>? = null,

  @SerialName("platform")
  val platform: Platform? = null,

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
) : SingBoxConfigInbound, SingBoxConfigListenFields {

  @Serializable
  enum class Stack {

    @SerialName("system")
    System,

    @SerialName("gvisor")
    Gvisor,

    @SerialName("mixed")
    Mixed,
  }

  @Serializable
  data class Platform(

    @SerialName("http_proxy")
    val httpProxy: HttpProxy? = null,
  ) {

    @Serializable
    data class HttpProxy(

      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("server")
      val server: String? = null,

      @SerialName("server_port")
      val serverPort: Int? = null,

      @SerialName("bypass_domain")
      val bypassDomain: List<String>? = null,

      @SerialName("match_domain")
      val matchDomain: List<String>? = null,
    )
  }
}
