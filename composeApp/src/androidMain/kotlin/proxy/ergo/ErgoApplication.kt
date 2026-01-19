package proxy.ergo

import android.app.Application
import android.os.Build
import io.nekohasekai.libbox.Libbox
import io.nekohasekai.libbox.SetupOptions
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.qualifier.qualifier
import proxy.ergo.coroutines.AppDispatchers
import proxy.ergo.di.appModule
import proxy.ergo.di.qualifiers.CoroutineScopes
import proxy.ergo.notifications.NotificationChannelController
import proxy.ergo.singbox.di.singBoxServiceModule

class ErgoApplication : Application() {

  private lateinit var scope: CoroutineScope
  private lateinit var dispatchers: AppDispatchers

  override fun onCreate() {
    super.onCreate()
    setupDi()
    setupNotifications()
    setupSingBox()
  }

  private fun setupDi() {
    startKoin {
      androidContext(this@ErgoApplication)
      modules(
        appModule(),
        singBoxServiceModule(),
      )
    }

    scope = get(qualifier<CoroutineScopes.App>())
    dispatchers = get()
  }

  private fun setupNotifications() {
    scope.launch {
      val notificationChannelController: NotificationChannelController = get()
      notificationChannelController.createChannels()
    }
  }

  private fun setupSingBox() {
    scope.launch(dispatchers.io) {
      val baseDir = filesDir
      baseDir.mkdirs()

      val workingDir = getExternalFilesDir(null) ?: return@launch
      workingDir.mkdirs()

      val tempDir = cacheDir
      tempDir.mkdirs()

      Libbox.setup(
        SetupOptions().apply {
          basePath = filesDir.path
          workingPath = workingDir.path
          tempPath = cacheDir.path
          fixAndroidStack =
              Build.VERSION.SDK_INT >= Build.VERSION_CODES.P ||
              Build.VERSION.SDK_INT in (Build.VERSION_CODES.N ..Build.VERSION_CODES.N_MR1) ||
              BuildConfig.DEBUG
          debug = BuildConfig.DEBUG
        },
      )
    }
  }
}
