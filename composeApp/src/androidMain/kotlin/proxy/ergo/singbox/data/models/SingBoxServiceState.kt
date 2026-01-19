package proxy.ergo.singbox.data.models

sealed class SingBoxServiceState(
  private val level: Int,
) {

  object Destroyed : SingBoxServiceState(level = 0)

  sealed class Created : SingBoxServiceState(level = 1)

  object Stopped : Created()

  object Starting : Created()

  object Stopping : Created()

  sealed class Started : SingBoxServiceState(level = 2)

  object Active : Started()

  object Idle : Started()

  fun atLeast(state: SingBoxServiceState): Boolean =
    level >= state.level

  fun atMost(state: SingBoxServiceState): Boolean =
    level <= state.level
}
