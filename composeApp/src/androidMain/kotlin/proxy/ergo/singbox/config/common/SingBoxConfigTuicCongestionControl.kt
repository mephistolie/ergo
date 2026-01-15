@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigTuicCongestionControl {

  @SerialName("cubic")
  Cubic,

  @SerialName("new_reno")
  NewReno,

  @SerialName("bbr")
  Bbr,
}
