package proxy.ergo.singbox.service

import android.content.pm.PackageManager
import android.net.IpPrefix
import android.net.ProxyInfo
import android.net.VpnService
import android.os.Build
import android.os.ParcelFileDescriptor
import androidx.annotation.RequiresApi
import io.nekohasekai.libbox.RoutePrefix
import io.nekohasekai.libbox.RoutePrefixIterator
import io.nekohasekai.libbox.StringIterator
import io.nekohasekai.libbox.TunOptions
import proxy.ergo.settings.SettingsRepository
import proxy.ergo.singbox.data.SingBoxConfigurationRepository
import java.net.InetAddress

class SingBoxServiceTunConfigurator(
  private val settingsRepository: SettingsRepository,
  private val configurationRepository: SingBoxConfigurationRepository,
) {

  fun VpnService.Builder.openTun(options: TunOptions): ParcelFileDescriptor? {
    setSession(SESSION_NAME)
    setMtu(options.mtu)

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
      setMetered(false)
    }

    val hasInet4Addresses = addTunAddresses(options.inet4Address)
    val hasInet6Addresses = addTunAddresses(options.inet6Address)

    if (options.autoRoute) {
      addDnsServer(options.dnsServerAddress.value)
      setRoutes(
        options = options,
        hasInet4Addresses = hasInet4Addresses,
        hasInet6Addresses = hasInet6Addresses,
      )
      setApplicationPackages(
        includedPackageIterator = options.includePackage,
        excludedPackageIterator = options.excludePackage,
      )
    }

    val isSystemProxyAvailable = options.isHTTPProxyEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q
    val isSystemProxyEnabled = isSystemProxyAvailable && settingsRepository.isSystemProxyEnabled()

    configurationRepository.isSystemProxyAvailable = isSystemProxyAvailable
    configurationRepository.isSystemProxyEnabled = isSystemProxyEnabled

    if (isSystemProxyEnabled) {
      setHttpProxy(
        ProxyInfo.buildDirectProxy(
          options.httpProxyServer,
          options.httpProxyServerPort,
          options.httpProxyBypassDomain.toList(),
        ),
      )
    }

    return establish()
  }

  private fun VpnService.Builder.addTunAddresses(iterator: RoutePrefixIterator): Boolean {
    var addressesAdded = false
    while (iterator.hasNext()) {
      addressesAdded = true
      val address = iterator.next()
      addAddress(address.address(), address.prefix())
    }
    return addressesAdded
  }

  private fun VpnService.Builder.setRoutes(
    options: TunOptions,
    hasInet4Addresses: Boolean,
    hasInet6Addresses: Boolean,
  ) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
      addRoutes(options.inet4RouteAddress, hasInet4Addresses, fullTunIp4Prefix)
      addRoutes(options.inet6RouteAddress, hasInet6Addresses, fullTunIp6Prefix)

      excludeRoutes(options.inet4RouteExcludeAddress)
      excludeRoutes(options.inet6RouteExcludeAddress)
    } else {
      addRoutes(options.inet4RouteRange)
      addRoutes(options.inet6RouteRange)
    }
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  private fun VpnService.Builder.addRoutes(
    routesIterator: RoutePrefixIterator,
    hasTunAddress: Boolean,
    fullTunRoute: IpPrefix,
  ) {
    if (routesIterator.hasNext()) {
      while (routesIterator.hasNext()) {
        addRoute(routesIterator.next().ipPrefix)
      }
    } else if (hasTunAddress) {
      addRoute(fullTunRoute)
    }
  }

  private fun VpnService.Builder.addRoutes(
    routesIterator: RoutePrefixIterator,
  ) {
    while (routesIterator.hasNext()) {
      val address = routesIterator.next()
      addRoute(address.address(), address.prefix())
    }
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  private fun VpnService.Builder.excludeRoutes(
    routesIterator: RoutePrefixIterator,
  ) {
    while (routesIterator.hasNext()) {
      excludeRoute(routesIterator.next().ipPrefix)
    }
  }

  private fun VpnService.Builder.setApplicationPackages(
    includedPackageIterator: StringIterator,
    excludedPackageIterator: StringIterator,
  ) {
    while (includedPackageIterator.hasNext()) {
      try {
        addAllowedApplication(includedPackageIterator.next())
      } catch (_: PackageManager.NameNotFoundException) {
      }
    }

    while (excludedPackageIterator.hasNext()) {
      try {
        addDisallowedApplication(excludedPackageIterator.next())
      } catch (_: PackageManager.NameNotFoundException) {
      }
    }
  }

  @get:RequiresApi(Build.VERSION_CODES.TIRAMISU)
  val RoutePrefix.ipPrefix
    get() = IpPrefix(InetAddress.getByName(address()), prefix())

  fun StringIterator.toList(): List<String> = buildList {
    while (hasNext()) {
      add(next())
    }
  }

  private companion object {

    private const val SESSION_NAME = "Ergo"

    @get:RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private val fullTunIp4Prefix: IpPrefix
      get() = IpPrefix(InetAddress.getByName("0.0.0.0"), 0)

    @get:RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private val fullTunIp6Prefix: IpPrefix
      get() = IpPrefix(InetAddress.getByName("::"), 0)
  }
}
