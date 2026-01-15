@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network strategy enum.
 */
@Serializable
enum class SingBoxConfigNetworkStrategy {

  @SerialName("default")
  Default,

  @SerialName("hybrid")
  Hybrid,

  @SerialName("fallback")
  Fallback,
}
