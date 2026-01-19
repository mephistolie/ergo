package proxy.ergo.settings

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class SettingsRepository(
  private val dataStore: SettingsDataStore,
) {

  fun isSystemProxyEnabled(): Boolean =
    runBlocking { dataStore.data.first().isSystemProxyEnabled }

  suspend fun disableMemoryLimit(): Boolean =
    dataStore.data.first().isSystemProxyEnabled
}
