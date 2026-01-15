@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonPrimitive

@Serializable(with = SingBoxConfigStringOrInteger.Serializer::class)
sealed interface SingBoxConfigStringOrInteger {

  @JvmInline
  @Serializable
  value class Integer(
    val value: Int,
  ) : SingBoxConfigStringOrInteger

  @JvmInline
  @Serializable
  value class Str(
    val value: String,
  ) : SingBoxConfigStringOrInteger

  private object Serializer :
    JsonContentPolymorphicSerializer<SingBoxConfigStringOrInteger>(
      SingBoxConfigStringOrInteger::class,
    ) {

    override fun selectDeserializer(
      element: JsonElement,
    ): DeserializationStrategy<SingBoxConfigStringOrInteger> =
      if (element.jsonPrimitive.isString) {
        Integer.serializer()
      } else {
        Str.serializer()
      }
  }
}
