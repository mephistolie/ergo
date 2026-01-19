package proxy.ergo.settings

import androidx.datastore.core.okio.OkioSerializer
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import okio.BufferedSink
import okio.BufferedSource

class JsonSerializer<T: Any>(
  private val serializer: KSerializer<T>,
  override val defaultValue: T,
) : OkioSerializer<T> {

  override suspend fun readFrom(source: BufferedSource): T {
    return try {
      Json.decodeFromString(serializer, source.readByteArray().decodeToString())
    } catch (_: SerializationException) {
      defaultValue
    }
  }

  override suspend fun writeTo(t: T, sink: BufferedSink) {
    sink.write(Json.encodeToString(serializer, t).encodeToByteArray())
  }

  companion object {

    inline fun <reified T: Any> create(defaultValue: T): JsonSerializer<T> {
      return JsonSerializer(
        serializer = serializer<T>(),
        defaultValue = defaultValue,
      )
    }
  }
}
