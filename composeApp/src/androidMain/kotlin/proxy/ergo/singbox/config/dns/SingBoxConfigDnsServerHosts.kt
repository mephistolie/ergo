@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import proxy.ergo.singbox.config.common.SingBoxConfigStringOrInteger

@Serializable
@SerialName("hosts")
data class SingBoxConfigDnsServerHosts(

  @SerialName("tag")
  override val tag: String? = null,

  @SerialName("path")
  val path: List<String>? = null,

  @SerialName("predefined")
  val predefined: Map<String, SingBoxConfigStringOrInteger>? = null,
) : SingBoxConfigDnsServer
