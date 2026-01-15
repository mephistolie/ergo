@file:Suppress("unused")

package proxy.ergo.singbox.config.experimental

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SingBoxConfigExperimentalCacheFile(

  @SerialName("enabled")
  val enabled: Boolean? = null,

  @SerialName("path")
  val path: String? = null,

  @SerialName("cache_id")
  val cacheId: String? = null,

  @SerialName("store_fakeip")
  val storeFakeIp: Boolean? = null,

  @SerialName("store_rdrc")
  val storeRdrc: Boolean? = null,

  @SerialName("rdrc_timeout")
  val rdrcTimeout: String? = null,
)
