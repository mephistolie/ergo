@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

@Serializable
sealed interface SingBoxConfigUdpOverTcp {

  val enabled: Boolean?

  @JvmInline
  @Serializable
  value class Primitive(
    override val enabled: Boolean,
  ) : SingBoxConfigUdpOverTcp

  @Serializable
  data class Object(
    @SerialName("enabled")
    override val enabled: Boolean? = null,
    @SerialName("version")
    val version: Version? = null,
  ) : SingBoxConfigUdpOverTcp {

    enum class Version {

      @SerialName("1")
      V1,

      @SerialName("2")
      V2,
    }
  }

  private object Serializer :
    JsonContentPolymorphicSerializer<SingBoxConfigUdpOverTcp>(
      SingBoxConfigUdpOverTcp::class,
    ) {

    override fun selectDeserializer(
      element: JsonElement,
    ): DeserializationStrategy<SingBoxConfigUdpOverTcp> = when (element) {
      is JsonPrimitive -> Primitive.serializer()
      is JsonObject -> Object.serializer()
      is JsonArray -> error("Unsupported type")
    }
  }
}
