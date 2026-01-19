package proxy.ergo.settings

import androidx.datastore.core.DataStore

class SettingsDataStore(
  factory: DataStoreFactory,
) : DataStore<SettingsSerializable> by factory.create(
  fileName = "settings.json",
  serializer = JsonSerializer.create(SettingsSerializable()),
)
