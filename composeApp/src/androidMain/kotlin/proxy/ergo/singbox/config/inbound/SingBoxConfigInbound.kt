@file:Suppress("unused")

package proxy.ergo.singbox.config.inbound

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

/**
 * Inbound configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigInbound {

  val tag: String?

  @Serializable
  data class UserWithName(
    @SerialName("name")
    val name: String,
    @SerialName("password")
    val password: String,
  )

  @Serializable
  data class UserWithUsername(
    @SerialName("username")
    val username: String,
    @SerialName("password")
    val password: String,
  )
}
