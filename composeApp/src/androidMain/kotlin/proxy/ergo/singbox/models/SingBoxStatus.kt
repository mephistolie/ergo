package proxy.ergo.singbox.models

class SingBoxStatus(
  val memory: Long,
  val goroutines: Int,
  val connectionsIn: Int,
  val connectionsOut: Int,
  val isTrafficAvailable: Boolean,
  val uplink: Long,
  val downlink: Long,
  val uplinkTotal: Long,
  val downlinkTotal: Long,
)
