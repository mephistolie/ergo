@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigSniffProtocol {

  @SerialName("http")
  Http,

  @SerialName("tls")
  Tls,

  @SerialName("quic")
  Quic,

  @SerialName("stun")
  Stun,

  @SerialName("dns")
  Dns,

  @SerialName("bittorrent")
  BitTorrent,

  @SerialName("dtls")
  Dtls,

  @SerialName("ssh")
  Ssh,

  @SerialName("rdp")
  Rdp,

  @SerialName("ntp")
  Ntp,
}
