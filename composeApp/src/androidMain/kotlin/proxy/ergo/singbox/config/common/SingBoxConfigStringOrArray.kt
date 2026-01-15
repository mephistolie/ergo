@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive

@Serializable(with = SingBoxConfigStringOrArray.Serializer::class)
sealed interface SingBoxConfigStringOrArray {

  @JvmInline
  @Serializable
  value class Primitive(
    val value: String,
  ) : SingBoxConfigStringOrArray

  @JvmInline
  @Serializable
  value class Array(
    val list: List<String>,
  ) : SingBoxConfigStringOrArray

  object Serializer : KSerializer<SingBoxConfigStringOrArray> {

    override val descriptor: SerialDescriptor =
      buildClassSerialDescriptor("SingBoxConfigStringOrArray")

    override fun serialize(
      encoder: Encoder,
      value: SingBoxConfigStringOrArray,
    ) {
      when (value) {
        is Primitive -> encoder.encodeString(value.value)
        is Array -> encoder.encodeSerializableValue(
          serializer = ListSerializer(String.serializer()),
          value = value.list,
        )
      }
    }

    override fun deserialize(decoder: Decoder): SingBoxConfigStringOrArray {
      require(decoder is JsonDecoder) { "This serializer only works with JSON" }

      return when (val element = decoder.decodeJsonElement()) {
        is JsonPrimitive -> Primitive(element.content)
        is JsonArray -> Array(
          element.mapNotNull { value ->
            value.jsonPrimitive.contentOrNull
          },
        )
        is JsonObject,
        JsonNull -> error("Illegal json format")
      }
    }
  }
}
