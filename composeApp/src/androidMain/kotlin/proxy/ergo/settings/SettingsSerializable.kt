package proxy.ergo.settings

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SettingsSerializable(

  @SerialName("systemProxyEnabled")
  val isSystemProxyEnabled: Boolean = false,

  @SerialName("disableMemoryLimit")
  val disableMemoryLimit: Boolean = false,
)
