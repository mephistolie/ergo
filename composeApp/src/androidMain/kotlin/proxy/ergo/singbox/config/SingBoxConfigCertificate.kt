@file:Suppress("unused")

package proxy.ergo.singbox.config

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Certificate configuration for sing-box.
 */
@Serializable
data class SingBoxConfigCertificate(

  @SerialName("store")
  val store: Store? = null,

  @SerialName("certificate")
  val certificate: List<String>? = null,

  @SerialName("certificate_path")
  val certificatePath: List<String>? = null,

  @SerialName("certificate_directory_path")
  val certificateDirectoryPath: List<String>? = null,
) {

  @Serializable
  enum class Store {

    @SerialName("system")
    System,

    @SerialName("mozilla")
    Mozilla,

    @SerialName("chrome")
    Chrome,

    @SerialName("none")
    None,
  }
}
