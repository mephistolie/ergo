package proxy.ergo.singbox.di

import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.scopedOf
import org.koin.core.qualifier.qualifier
import org.koin.dsl.module
import proxy.ergo.di.qualifiers.CoroutineScopes
import proxy.ergo.singbox.SingBoxDnsResolver
import proxy.ergo.singbox.SingBoxPlatformInterface
import proxy.ergo.singbox.SingBoxStatusTracker
import proxy.ergo.singbox.data.SingBoxStatusNotificationRepository
import proxy.ergo.singbox.service.SingBoxServiceForegroundDelegate
import proxy.ergo.singbox.service.SingBoxServiceTunConfigurator
import proxy.ergo.singbox.service.SingBoxServiceVpn

fun singBoxServiceModule(): Module = module {

  scope<SingBoxServiceVpn> {

    scoped<SingBoxDnsResolver> {
      SingBoxDnsResolver(
        connectionRepository = get(),
      )
    }

    scoped<SingBoxPlatformInterface> {
      SingBoxPlatformInterface(
        connectionRepository = get(),
        connectivityManager = get(),
        notificationController = get(),
        dnsResolver = get(),
        packageManager = get(),
        scope = get(qualifier = qualifier<CoroutineScopes.App>()),
      )
    }

    scopedOf(::SingBoxStatusNotificationRepository)

    factory<SingBoxServiceForegroundDelegate> { params ->
      SingBoxServiceForegroundDelegate(
        service = params.get(),
        statusNotificationRepository = get(),
        dispatchers = get(),
      )
    }

    factoryOf(::SingBoxServiceTunConfigurator)

    factory<SingBoxStatusTracker> {
      SingBoxStatusTracker(
        statusNotificationRepository = get(),
        notificationManager = get(),
        context = get(),
      )
    }
  }
}
