package proxy.ergo.di

import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.os.PowerManager
import androidx.core.content.getSystemService
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.qualifier.qualifier
import org.koin.dsl.bind
import org.koin.dsl.module
import proxy.ergo.android.ConnectionRepository
import proxy.ergo.coroutines.AppDispatchers
import proxy.ergo.di.qualifiers.CoroutineScopes
import proxy.ergo.notifications.NotificationChannelController
import proxy.ergo.notifications.NotificationController
import proxy.ergo.settings.DataStoreFactory
import proxy.ergo.settings.IOProvider
import proxy.ergo.settings.IOProviderImpl
import proxy.ergo.settings.SettingsDataStore
import proxy.ergo.settings.SettingsRepository
import proxy.ergo.singbox.data.SingBoxConfigurationRepository
import proxy.ergo.singbox.data.SingBoxStatusRepository

fun appModule() = module {

  singleOf(::connectivityManager)
  singleOf(::notificationManager)
  singleOf(::powerManager)
  singleOf(::packageManager)

  single<CoroutineScope>(qualifier = qualifier<CoroutineScopes.App>()) {
    ProcessLifecycleOwner.get().lifecycleScope
  }
  single { AppDispatchers() }

  factoryOf(::NotificationChannelController)
  factoryOf(::NotificationController)

  singleOf(::IOProviderImpl) bind IOProvider::class
  singleOf(::DataStoreFactory)

  singleOf(::SettingsDataStore)
  singleOf(::SettingsRepository)

  singleOf(::SingBoxConfigurationRepository)
  singleOf(::SingBoxStatusRepository)

  single {
    ConnectionRepository(
      connectivityManager = get(),
      scope = get(qualifier = qualifier<CoroutineScopes.App>()),
    )
  }
}

private fun connectivityManager(context: Context): ConnectivityManager =
  context.getSystemService<ConnectivityManager>() as ConnectivityManager

private fun notificationManager(context: Context): NotificationManager =
  context.getSystemService<NotificationManager>() as NotificationManager

private fun powerManager(context: Context): PowerManager =
  context.getSystemService<PowerManager>() as PowerManager

private fun packageManager(context: Context): PackageManager =
  context.packageManager
