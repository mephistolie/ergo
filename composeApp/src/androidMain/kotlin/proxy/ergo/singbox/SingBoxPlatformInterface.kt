package proxy.ergo.singbox

import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiInfo
import android.os.Build
import android.os.Process
import android.system.OsConstants
import android.util.Log
import io.nekohasekai.libbox.ConnectionOwner
import io.nekohasekai.libbox.InterfaceUpdateListener
import io.nekohasekai.libbox.Libbox
import io.nekohasekai.libbox.LocalDNSTransport
import io.nekohasekai.libbox.NetworkInterfaceIterator
import io.nekohasekai.libbox.Notification
import io.nekohasekai.libbox.PlatformInterface
import io.nekohasekai.libbox.StringIterator
import io.nekohasekai.libbox.TunOptions
import io.nekohasekai.libbox.WIFIState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import proxy.ergo.android.ConnectionRepository
import proxy.ergo.notifications.NotificationController
import java.net.Inet4Address
import java.net.Inet6Address
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.InterfaceAddress
import io.nekohasekai.libbox.NetworkInterface as LibboxNetworkInterface
import java.net.NetworkInterface
import java.security.KeyStore
import kotlin.apply
import kotlin.collections.find
import kotlin.collections.firstOrNull
import kotlin.collections.getOrPut
import kotlin.collections.map
import kotlin.collections.mapNotNull
import kotlin.collections.reduceOrNull
import kotlin.collections.toList
import kotlin.getOrElse
import kotlin.io.encoding.Base64
import kotlin.onFailure
import kotlin.onSuccess
import kotlin.runCatching
import kotlin.takeIf
import kotlin.text.orEmpty
import kotlin.text.trim
import kotlin.text.trimIndent
import kotlin.time.Duration.Companion.milliseconds

open class SingBoxPlatformInterface(
  private val connectionRepository: ConnectionRepository,
  private val connectivityManager: ConnectivityManager,
  private val notificationController: NotificationController,
  private val dnsResolver: SingBoxDnsResolver,
  private val packageManager: PackageManager,
  private val scope: CoroutineScope,
) : PlatformInterface {

  private val listenInterfaceUpdatesJobs: MutableMap<InterfaceUpdateListener, Job> = mutableMapOf()

  override fun usePlatformAutoDetectInterfaceControl(): Boolean = true

  override fun autoDetectInterfaceControl(fd: Int): Unit = Unit

  override fun openTun(options: TunOptions?): Int = error("Tun isn't supported")

  override fun useProcFS(): Boolean = Build.VERSION.SDK_INT < Build.VERSION_CODES.Q

  override fun findConnectionOwner(
    ipProtocol: Int,
    sourceAddress: String?,
    sourcePort: Int,
    destinationAddress: String?,
    destinationPort: Int
  ): ConnectionOwner = try {
    val uid = connectivityManager.getConnectionOwnerUid(
      ipProtocol,
      InetSocketAddress(sourceAddress, sourcePort),
      InetSocketAddress(destinationAddress, destinationPort),
    )

    if (uid == Process.INVALID_UID) {
      error("android: connection owner not found")
    }

    ConnectionOwner().apply {
      userId = uid

      val packageName = packageManager.getPackagesForUid(uid)?.firstOrNull().orEmpty()
      userName = packageName
      androidPackageName = packageName
    }
  } catch (e: Exception) {
    Log.e("PlatformInterface", "getConnectionOwnerUid", e)
    e.printStackTrace(System.err)
    throw e
  }

  @Synchronized
  override fun startDefaultInterfaceMonitor(listener: InterfaceUpdateListener?) {
    if (listener == null) {
      return
    }

    listenInterfaceUpdatesJobs.getOrPut(listener) {
      connectionRepository.connectionState
        .onEach { connectionState ->
          val activeNetwork = connectionState.activeNetwork
            ?: return@onEach listener.updateDefaultInterface("", -1, false, false)
          val interfaceName =
            connectivityManager.getLinkProperties(activeNetwork)?.interfaceName ?: return@onEach
          listener.updateDefaultInterface(interfaceName, -1, false, false)
          repeat(10) {
            runCatching { NetworkInterface.getByName(interfaceName).index }
              .onSuccess { interfaceIndex ->
                listener.updateDefaultInterface(interfaceName, interfaceIndex, false, false)
              }
              .onFailure {
                delay(1.milliseconds)
              }
          }
        }
        .launchIn(scope)
    }
  }

  @Synchronized
  override fun closeDefaultInterfaceMonitor(listener: InterfaceUpdateListener?) {
    listenInterfaceUpdatesJobs.remove(listener)
  }

  override fun getInterfaces(): NetworkInterfaceIterator {
    val networks = connectionRepository.connectionState.value.availableNetworks
    val networkInterfaces =
      runCatching { NetworkInterface.getNetworkInterfaces().toList() }.getOrElse { emptyList() }
    val interfaceIterator: Iterator<LibboxNetworkInterface> = networks.mapNotNull { network ->
      LibboxNetworkInterface().apply {
        val linkProperties =
          connectivityManager.getLinkProperties(network) ?: return@mapNotNull null
        val networkCapabilities =
          connectivityManager.getNetworkCapabilities(network) ?: return@mapNotNull null
        val networkInterface =
          networkInterfaces.find { it.name == linkProperties.interfaceName }
            ?: return@mapNotNull null
        val hasNetworkCapability =
          networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)

        name = linkProperties.interfaceName
        dnsServer = linkProperties.dnsServers.mapNotNull(InetAddress::getHostAddress).stringIterator
        type = when {
          networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> Libbox.InterfaceTypeWIFI
          networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> Libbox.InterfaceTypeCellular
          networkCapabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> Libbox.InterfaceTypeEthernet
          else -> Libbox.InterfaceTypeOther
        }
        index = networkInterface.index
        runCatching {
          mtu = networkInterface.mtu
        }
        addresses =
          networkInterface.interfaceAddresses.map { address -> address.cidr }.stringIterator
        flags = listOfNotNull(
          OsConstants.IFF_UP.takeIf { hasNetworkCapability },
          OsConstants.IFF_RUNNING.takeIf { hasNetworkCapability },
          OsConstants.IFF_LOOPBACK.takeIf { networkInterface.isLoopback },
          OsConstants.IFF_POINTOPOINT.takeIf { networkInterface.isPointToPoint },
          OsConstants.IFF_MULTICAST.takeIf { networkInterface.supportsMulticast() }
        ).reduceOrNull { flags, flag -> flags or flag } ?: 0
        metered = !networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
      }
    }.iterator()

    return object : NetworkInterfaceIterator {

      override fun hasNext(): Boolean = interfaceIterator.hasNext()

      override fun next(): LibboxNetworkInterface = interfaceIterator.next()
    }
  }

  override fun underNetworkExtension(): Boolean = false

  override fun includeAllNetworks(): Boolean = false

  override fun clearDNSCache(): Unit = Unit

  override fun readWIFIState(): WIFIState? {
    val activeNetwork = connectionRepository.connectionState.value.activeNetwork ?: return null
    val activeNetworkCapabilities =
      connectivityManager.getNetworkCapabilities(activeNetwork) ?: return null
    val wifiInfo = activeNetworkCapabilities.transportInfo as? WifiInfo ?: return null

    if (wifiInfo.ssid == UNKNOWN_SSID) {
      return emptyWifiState
    }

    return WIFIState(
      wifiInfo.ssid.trim('\"'),
      wifiInfo.bssid,
    )
  }

  override fun localDNSTransport(): LocalDNSTransport = dnsResolver

  override fun systemCertificates(): StringIterator {
    val certificates = mutableListOf<String>()
    val keyStore = KeyStore.getInstance("AndroidCAStore")
    if (keyStore != null) {
      keyStore.load(null, null)
      val aliases = keyStore.aliases()
      while (aliases.hasMoreElements()) {
        val cert = keyStore.getCertificate(aliases.nextElement())
        certificates.add(
          """
          -----BEGIN CERTIFICATE-----
          ${Base64.encode(cert.encoded)}
          -----END CERTIFICATE-----
          """.trimIndent(),
        )
      }
    }
    return certificates.stringIterator
  }

  override fun sendNotification(notification: Notification?) {
    if (notification == null) return
    notificationController.sendSingBoxNotification(params = notification)
  }

  private companion object {

    private const val UNKNOWN_SSID = "<unknown ssid>"

    private val emptyWifiState = WIFIState("", "")
  }
}

private val List<String>.stringIterator: StringIterator
  get() {
    val iterator = iterator()
    return object : StringIterator {

      override fun len(): Int = size

      override fun hasNext(): Boolean = iterator.hasNext()

      override fun next(): String = iterator.next()
    }
  }

private val InterfaceAddress.cidr: String
  get() {
    val hostAddress = when (address) {
      is Inet4Address -> address.hostAddress
      is Inet6Address -> Inet6Address.getByAddress(address.address).hostAddress
      else -> error("Unsupported InterfaceAddress")
    }
    return "$hostAddress/$networkPrefixLength"
  }
