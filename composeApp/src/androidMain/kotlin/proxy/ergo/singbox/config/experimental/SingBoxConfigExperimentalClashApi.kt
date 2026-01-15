@file:Suppress("unused")

package proxy.ergo.singbox.config.experimental

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigClashMode

@Serializable
data class SingBoxConfigExperimentalClashApi(

  @SerialName("external_controller")
  val externalController: String? = null,

  @SerialName("external_ui")
  val externalUi: String? = null,

  @SerialName("external_ui_download_url")
  val externalUiDownloadUrl: String? = null,

  @SerialName("external_ui_download_detour")
  val externalUiDownloadDetour: String? = null,

  @SerialName("secret")
  val secret: String? = null,

  @SerialName("default_mode")
  val defaultMode: SingBoxConfigClashMode? = null,

  @SerialName("access_control_allow_origin")
  val accessControlAllowOrigin: List<String>? = null,

  @SerialName("access_control_allow_private_network")
  val accessControlAllowPrivateNetwork: Boolean? = null,
)
