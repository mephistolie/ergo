@file:Suppress("unused")

package proxy.ergo.singbox.config.route

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed interface SingBoxConfigRuleSet {

  val type: String?

  val tag: String

  @Serializable
  @SerialName(Inline.TYPE)
  data class Inline(

    @SerialName("tag")
    override val tag: String,

    @SerialName("rules")
    val rules: List<SingBoxConfigRouteRule>,
  ) : SingBoxConfigRuleSet {

    override val type: String? = null

    companion object {
      const val TYPE = "inline"
    }
  }

  @Serializable
  @SerialName(LocalFile.TYPE)
  data class LocalFile(

    @SerialName("tag")
    override val tag: String,

    @SerialName("format")
    val format: Format,

    @SerialName("path")
    val path: String,
  ) : SingBoxConfigRuleSet {

    @SerialName("type")
    override val type: String = TYPE

    companion object {
      const val TYPE = "local"
    }
  }

  @Serializable
  @SerialName(RemoteFile.TYPE)
  data class RemoteFile(

    @SerialName("tag")
    override val tag: String,

    @SerialName("format")
    val format: Format,

    @SerialName("path")
    val url: String,

    @SerialName("download_detour")
    val downloadDetour: String? = null,

    @SerialName("update_interval")
    val updateInterval: String? = null,
  ) : SingBoxConfigRuleSet {

    @SerialName("type")
    override val type: String = TYPE

    companion object {
      const val TYPE = "remote"
    }
  }

  enum class Format {

    @SerialName("source")
    Source,

    @SerialName("binary")
    Binary,
  }
}
