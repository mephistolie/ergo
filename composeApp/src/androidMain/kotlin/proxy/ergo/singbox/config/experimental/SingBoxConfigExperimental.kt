@file:Suppress("unused")

package proxy.ergo.singbox.config.experimental

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Experimental features configuration for sing-box.
 */
@Serializable
data class SingBoxConfigExperimental(

  @SerialName("cache_file")
  val cacheFile: SingBoxConfigExperimentalCacheFile? = null,

  @SerialName("clash_api")
  val clashApi: SingBoxConfigExperimentalClashApi? = null,

  @SerialName("v2ray_api")
  val v2rayApi: SingBoxConfigExperimentalV2RayApi? = null,
)
