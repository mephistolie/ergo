@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigSniffClient {

  @SerialName("chromium")
  Chromium,

  @SerialName("safari")
  Safari,

  @SerialName("firefox")
  Firefox,

  @SerialName("quic-go")
  QuicGo,
}
