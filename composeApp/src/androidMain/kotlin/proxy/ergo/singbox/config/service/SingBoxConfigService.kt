@file:Suppress("unused")

package proxy.ergo.singbox.config.service

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

/**
 * Service configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface  SingBoxConfigService {

  val tag: String?
}
