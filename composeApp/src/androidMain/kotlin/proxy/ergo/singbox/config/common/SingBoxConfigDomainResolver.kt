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

@Serializable(with = SingBoxConfigDomainResolver.Serializer::class)
sealed interface SingBoxConfigDomainResolver {

  val server: String

  @JvmInline
  @Serializable
  value class Primitive(
    override val server: String,
  ) : SingBoxConfigDomainResolver

  @Serializable
  data class Object(

    @SerialName("server")
    override val server: String,

    @SerialName("strategy")
    val strategy: SingBoxConfigDomainStrategy? = null,

    @SerialName("disable_cache")
    val disableCache: Boolean? = null,

    @SerialName("rewrite_ttl")
    val rewriteTtl: String? = null,

    @SerialName("client_subnet")
    val clientSubnet: String? = null,
  ) : SingBoxConfigDomainResolver

  private object Serializer :
    JsonContentPolymorphicSerializer<SingBoxConfigDomainResolver>(
      SingBoxConfigDomainResolver::class,
    ) {

    override fun selectDeserializer(
      element: JsonElement,
    ): DeserializationStrategy<SingBoxConfigDomainResolver> = when (element) {
      is JsonPrimitive -> Primitive.serializer()
      is JsonObject -> Object.serializer()
      is JsonArray -> error("Unsupported type")
    }
  }
}
