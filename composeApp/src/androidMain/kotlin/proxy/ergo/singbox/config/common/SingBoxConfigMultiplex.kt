@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Multiplex configuration.
 */
sealed interface SingBoxConfigMultiplex {

  val enabled: Boolean?

  val padding: Boolean?

  val brutal: Brutal?

  @Serializable
  data class Inbound(

    @SerialName("enabled")
    override val enabled: Boolean? = null,

    @SerialName("padding")
    override val padding: Boolean? = null,

    @SerialName("brutal")
    override val brutal: Brutal? = null,
  ) : SingBoxConfigMultiplex

  @Serializable
  data class Outbound(

    @SerialName("enabled")
    override val enabled: Boolean? = null,

    @SerialName("protocol")
    val protocol: SingBoxConfigSniffProtocol? = null,

    @SerialName("max_connections")
    val maxConnections: Int? = null,

    @SerialName("min_streams")
    val minStreams: Int? = null,

    @SerialName("max_streams")
    val maxStreams: Int? = null,

    @SerialName("padding")
    override val padding: Boolean? = null,

    @SerialName("brutal")
    override val brutal: Brutal? = null,
  ) : SingBoxConfigMultiplex {

    @Serializable
    enum class Protocol {

      @SerialName("smux")
      Smux,

      @SerialName("yamux")
      Yamux,

      @SerialName("h2mux")
      H2mux,
    }
  }

  @Serializable
  data class Brutal(

    @SerialName("enabled")
    val enabled: Boolean? = null,

    @SerialName("up_mbps")
    val upMbps: Int? = null,

    @SerialName("down_mbps")
    val downMbps: Int? = null,
  )
}
