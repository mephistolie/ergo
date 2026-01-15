@file:Suppress("unused")

package proxy.ergo.singbox.config.inbound

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigTuicCongestionControl
import proxy.ergo.singbox.config.common.SingBoxConfigListenFields
import proxy.ergo.singbox.config.common.SingBoxConfigTls

@Serializable
@SerialName("tuic")
data class SingBoxConfigInboundTuic(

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

  @SerialName("users")
  val users: List<User>,

  @SerialName("congestion_control")
  val congestionControl: SingBoxConfigTuicCongestionControl? = null,

  @SerialName("auth_timeout")
  val authTimeout: String? = null,

  @SerialName("zero_rtt_handshake")
  val zeroRttHandshake: Boolean? = null,

  @SerialName("heartbeat")
  val heartbeat: String? = null,

  @SerialName("tls")
  val tls: SingBoxConfigTls.Inbound,
) : SingBoxConfigInbound, SingBoxConfigListenFields {

  @Serializable
  data class User(

    @SerialName("name")
    val name: String,

    @SerialName("uuid")
    val uuid: String,

    @SerialName("password")
    val password: String? = null,
  )
}
