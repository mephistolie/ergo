@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigClashMode {

  @SerialName("direct")
  Direct,

  @SerialName("global")
  Global,

  @SerialName("rule")
  Rule,
}
