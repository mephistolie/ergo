@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

/**
 * V2Ray transport configuration sealed interface.
 */
@Serializable
@JsonClassDiscriminator("type")
@OptIn(ExperimentalSerializationApi::class)
sealed interface SingBoxConfigV2RayTransport {

  @Serializable
  @SerialName(Http.TYPE)
  data class Http(
    @SerialName("host")
    val host: List<String>? = null,
    @SerialName("path")
    val path: String? = null,
    @SerialName("method")
    val method: String? = null,
    @SerialName("headers")
    val headers: Map<String, String>? = null,
    @SerialName("idle_timeout")
    val idleTimeout: String? = null,
    @SerialName("ping_timeout")
    val pingTimeout: String? = null,
  ) : SingBoxConfigV2RayTransport {

    companion object Companion {

      const val TYPE = "http"
    }
  }

  @Serializable
  @SerialName(Ws.TYPE)
  data class Ws(
    @SerialName("path")
    val path: String? = null,
    @SerialName("headers")
    val headers: Map<String, String>? = null,
    @SerialName("max_early_data")
    val maxEarlyData: Int? = null,
    @SerialName("early_data_header_name")
    val earlyDataHeaderName: String? = null,
  ) : SingBoxConfigV2RayTransport {

    companion object Companion {

      const val TYPE = "ws"
    }
  }

  @Serializable
  @SerialName(Quic.TYPE)
  class Quic : SingBoxConfigV2RayTransport {

    companion object Companion {

      const val TYPE = "quic"
    }
  }

  @Serializable
  @SerialName(Grpc.TYPE)
  data class Grpc(
    @SerialName("service_name")
    val serviceName: String? = null,
    @SerialName("idle_timeout")
    val idleTimeout: String? = null,
    @SerialName("ping_timeout")
    val pingTimeout: String? = null,
    @SerialName("permit_without_stream")
    val permitWithoutStream: Boolean? = null,
  ) : SingBoxConfigV2RayTransport {

    companion object Companion {

      const val TYPE = "grpc"
    }
  }

  @Serializable
  @SerialName(HttpUpgrade.TYPE)
  data class HttpUpgrade(
    @SerialName("host")
    val host: String? = null,
    @SerialName("path")
    val path: String? = null,
    @SerialName("headers")
    val headers: Map<String, String>? = null,
  ) : SingBoxConfigV2RayTransport {

    companion object Companion {

      const val TYPE = "httpupgrade"
    }
  }
}
