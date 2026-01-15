@file:Suppress("unused")

package proxy.ergo.singbox.config.dns

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

/**
 * DNS server configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigDnsServer {

  val tag: String?
}
