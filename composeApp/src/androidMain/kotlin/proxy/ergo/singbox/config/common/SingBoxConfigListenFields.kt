@file:Suppress("unused")

package proxy.ergo.singbox.config.common

/**
 * Shared listen fields for inbound configurations.
 */
interface SingBoxConfigListenFields {

  val listen: String?

  val listenPort: Int?

  val bindInterface: String?

  val routingMark: Int?

  val reuseAddr: Boolean?

  val netns: String?

  val tcpFastOpen: Boolean?

  val tcpMultiPath: Boolean?

  val disableTcpKeepAlive: Boolean?

  val tcpKeepAlive: String?

  val tcpKeepAliveInterval: String?

  val udpFragment: Boolean?

  val udpTimeout: String?

  val detour: String?
}
