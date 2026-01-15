@file:Suppress("unused")

package proxy.ergo.singbox.config.inbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigListenFields
import proxy.ergo.singbox.config.common.SingBoxConfigHandshake

@Serializable
@SerialName("shadowtls")
data class SingBoxConfigInboundShadowTls(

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

  @SerialName("version")
  val version: Version,

  @SerialName("password")
  val password: String? = null,

  @SerialName("users")
  val users: List<SingBoxConfigInbound.UserWithName>? = null,

  @SerialName("handshake")
  val handshake: SingBoxConfigHandshake,

  @SerialName("handshake_for_server_name")
  val handshakeForServerName: Map<String, SingBoxConfigHandshake>? = null,

  @SerialName("strict_mode")
  val strictMode: Boolean? = null,

  @SerialName("wildcard_sni")
  val wildcardSni: WildcardSni? = null,
) : SingBoxConfigInbound, SingBoxConfigListenFields {

  @Serializable
  enum class Version {

    @SerialName("1")
    V1,

    @SerialName("2")
    V2,

    @SerialName("3")
    V3,
  }

  @Serializable
  enum class WildcardSni {

    @SerialName("off")
    Off,

    @SerialName("authed")
    Authed,

    @SerialName("all")
    All,
  }
}
