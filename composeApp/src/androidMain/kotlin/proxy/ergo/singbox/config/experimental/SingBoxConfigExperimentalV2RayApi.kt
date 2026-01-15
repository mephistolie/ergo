@file:Suppress("unused")

package proxy.ergo.singbox.config.experimental

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SingBoxConfigExperimentalV2RayApi(

  @SerialName("listen")
  val listen: String? = null,

  @SerialName("stats")
  val stats: Stats? = null,
) {

  @Serializable
  data class Stats(

    @SerialName("enabled")
    val enabled: Boolean? = null,

    @SerialName("inbounds")
    val inbounds: List<String>? = null,

    @SerialName("outbounds")
    val outbounds: List<String>? = null,

    @SerialName("users")
    val users: List<String>? = null,
  )
}
