@file:Suppress("unused")

package proxy.ergo.singbox.config.outbound

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

/**
 * Outbound configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigOutbound {

  val tag: String?
}
