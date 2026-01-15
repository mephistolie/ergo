@file:Suppress("unused")

package proxy.ergo.singbox.config

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Log configuration for sing-box.
 */
@Serializable
data class SingBoxConfigLog(

  @SerialName("disabled")
  val disabled: Boolean? = null,

  @SerialName("level")
  val level: Level? = null,

  @SerialName("output")
  val output: String? = null,

  @SerialName("timestamp")
  val timestamp: Boolean? = null,
) {

  @Serializable
  enum class Level {

    @SerialName("trace")
    Trace,

    @SerialName("debug")
    Debug,

    @SerialName("info")
    Info,

    @SerialName("warn")
    Warn,

    @SerialName("error")
    Error,

    @SerialName("fatal")
    Fatal,

    @SerialName("panic")
    Panic,
  }
}
