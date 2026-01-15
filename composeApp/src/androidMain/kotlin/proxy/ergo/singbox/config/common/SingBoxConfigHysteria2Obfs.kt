@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SingBoxConfigHysteria2Obfs(

  @SerialName("type")
  val type: String,

  @SerialName("password")
  val password: String,
)
