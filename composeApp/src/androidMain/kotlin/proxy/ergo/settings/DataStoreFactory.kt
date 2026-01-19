package proxy.ergo.settings

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.core.okio.OkioSerializer
import androidx.datastore.core.okio.OkioStorage

class DataStoreFactory(
  private val io: IOProvider,
) {

  fun <T> create(fileName: String, serializer: OkioSerializer<T>): DataStore<T> {
    return DataStoreFactory.create(
      storage = OkioStorage(
        fileSystem = io.fileSystem,
        serializer = serializer,
        producePath = { io.filesDir.resolve(fileName) },
      ),
    )
  }
}
