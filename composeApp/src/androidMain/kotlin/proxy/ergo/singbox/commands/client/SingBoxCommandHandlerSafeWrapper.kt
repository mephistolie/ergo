package proxy.ergo.singbox.commands.client

import android.util.Log
import io.nekohasekai.libbox.CommandClientHandler
import io.nekohasekai.libbox.ConnectionEvents
import io.nekohasekai.libbox.LogEntry
import io.nekohasekai.libbox.LogIterator
import io.nekohasekai.libbox.OutboundGroup
import io.nekohasekai.libbox.OutboundGroupIterator
import io.nekohasekai.libbox.StatusMessage
import io.nekohasekai.libbox.StringIterator
import proxy.ergo.singbox.models.SingBoxClashMode
import proxy.ergo.singbox.models.SingBoxConnectionEvents
import proxy.ergo.singbox.models.SingBoxStatus
import proxy.ergo.utils.toList
import kotlin.collections.ifEmpty

class SingBoxCommandHandlerSafeWrapper(
  private val innerHandler: SingBoxCommandHandler,
) : CommandClientHandler {

  override fun connected() {
    Log.d(TAG, "Client connected")
    innerHandler.connected()
  }

  override fun disconnected(message: String?) {
    Log.d(TAG, "Client disconnected: $message")
    innerHandler.disconnected()
  }

  override fun writeStatus(message: StatusMessage?) {
    if (message == null) {
      return
    }

    innerHandler.updateStatus(message.status)
  }

  override fun setDefaultLogLevel(level: Int): Unit = innerHandler.setDefaultLogLevel(level)

  override fun writeLogs(messageList: LogIterator?) {
    if (messageList == null) {
      return
    }

    val logs = messageList.toList()
    innerHandler.writeLogs(logs)
  }

  override fun clearLogs(): Unit = innerHandler.clearLogs()

  override fun writeGroups(message: OutboundGroupIterator?) {
    if (message == null) {
      return
    }

    innerHandler.updateGroups(message.toList())
  }

  override fun initializeClashMode(
    modeList: StringIterator?,
    currentMode: String?,
  ) {
    if (modeList == null || currentMode == null) {
      return
    }

    val modes = modeList.toList().mapNotNull { it.clashMode }.ifEmpty { return }
    val currentMode = currentMode.clashMode ?: return

    innerHandler.initializeClashMode(modes, currentMode)
  }

  override fun updateClashMode(newMode: String?) {
    val mode = newMode.clashMode ?: return
    innerHandler.updateClashMode(mode)
  }

  override fun writeConnectionEvents(events: ConnectionEvents?) {
    if (events == null) {
      return
    }

    innerHandler.sendConnectionEvents(events.connectionEvents)
  }

  private val StatusMessage.status: SingBoxStatus
    get() = SingBoxStatus(
      memory = memory,
      goroutines = goroutines,
      connectionsIn = connectionsIn,
      connectionsOut = connectionsOut,
      isTrafficAvailable = trafficAvailable,
      uplink = uplink,
      downlink = downlink,
      uplinkTotal = uplinkTotal,
      downlinkTotal = downlinkTotal,
    )

  private fun LogIterator.toList(): List<LogEntry> = buildList {
    while (hasNext()) {
      add(next())
    }
  }

  private fun OutboundGroupIterator.toList(): List<OutboundGroup> = buildList {
    while (hasNext()) {
      add(next())
    }
  }

  private val String?.clashMode: SingBoxClashMode?
    get() = if (this != null) {
      SingBoxClashMode.entries.firstOrNull { mode ->
        mode.name.equals(this, ignoreCase = true)
      }
    } else {
      null
    }

  private val ConnectionEvents.connectionEvents: SingBoxConnectionEvents
    get() = SingBoxConnectionEvents(
      reset = reset,
    )

  private companion object {

    private const val TAG = "SingBoxCommandClient"
  }
}
