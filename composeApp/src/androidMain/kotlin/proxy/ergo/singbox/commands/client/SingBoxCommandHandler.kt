package proxy.ergo.singbox.commands.client

import io.nekohasekai.libbox.ConnectionEvents
import io.nekohasekai.libbox.LogEntry
import io.nekohasekai.libbox.OutboundGroup
import proxy.ergo.singbox.models.SingBoxClashMode
import proxy.ergo.singbox.models.SingBoxConnectionEvents
import proxy.ergo.singbox.models.SingBoxStatus

interface SingBoxCommandHandler {

  fun connected(): Unit = Unit

  fun disconnected(): Unit = Unit

  fun updateStatus(status: SingBoxStatus): Unit = Unit

  fun setDefaultLogLevel(level: Int): Unit = Unit

  fun writeLogs(message: List<LogEntry>): Unit = Unit

  fun clearLogs(): Unit = Unit

  fun updateGroups(groups: List<OutboundGroup>): Unit = Unit

  fun initializeClashMode(
    modeList: List<SingBoxClashMode>,
    currentMode: SingBoxClashMode,
  ): Unit = Unit

  fun updateClashMode(newMode: SingBoxClashMode): Unit = Unit

  fun sendConnectionEvents(events: SingBoxConnectionEvents): Unit = Unit
}
