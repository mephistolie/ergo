@file:Suppress("unused")

package proxy.ergo.singbox.config.common

/**
 * Shared dial fields for outbound configurations.
 */
interface SingBoxConfigDialFields {

  val detour: String?

  val bindInterface: String?

  val inet4BindAddress: String?

  val inet6BindAddress: String?

  val bindAddressNoPort: Boolean?

  val routingMark: Int?

  val reuseAddr: Boolean?

  val netns: String?

  val connectTimeout: String?

  val tcpFastOpen: Boolean?

  val tcpMultiPath: Boolean?

  val disableTcpKeepAlive: Boolean?

  val tcpKeepAlive: String?

  val tcpKeepAliveInterval: String?

  val udpFragment: Boolean?

  val domainResolver: SingBoxConfigDomainResolver?

  val networkStrategy: SingBoxConfigNetworkStrategy?

  val networkType: List<SingBoxConfigNetworkType>?

  val fallbackNetworkType: List<SingBoxConfigNetworkType>?

  val fallbackDelay: String?
}
