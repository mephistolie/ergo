package proxy.ergo.singbox.data

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.updateAndGet
import proxy.ergo.singbox.data.models.SingBoxServiceError
import proxy.ergo.singbox.data.models.SingBoxServiceState

class SingBoxStatusRepository {

  val stateFlow: StateFlow<SingBoxServiceState> field = MutableStateFlow<SingBoxServiceState>(
    value = SingBoxServiceState.Destroyed,
  )

  val errorsFlow: SharedFlow<SingBoxServiceError> field = MutableSharedFlow(
    extraBufferCapacity = 1,
    onBufferOverflow = BufferOverflow.DROP_OLDEST,
  )

  fun exchangeAtLeastState(
    expected: SingBoxServiceState,
    new: SingBoxServiceState,
  ): Boolean = exchangeState(
    expected = expected,
    new = new,
    predicate = SingBoxServiceState::atLeast,
  )

  fun exchangeAtMostState(
    expected: SingBoxServiceState,
    new: SingBoxServiceState,
  ): Boolean = exchangeState(
    expected = expected,
    new = new,
    predicate = SingBoxServiceState::atMost,
  )

  private fun exchangeState(
    expected: SingBoxServiceState,
    new: SingBoxServiceState,
    predicate: SingBoxServiceState.(SingBoxServiceState) -> Boolean,
  ): Boolean = updateState(
    newState = new,
    updateCondition = { currentState -> currentState.predicate(expected) }
  )

  fun updateState(
    newState: SingBoxServiceState,
    updateCondition: (SingBoxServiceState) -> Boolean = { true },
  ): Boolean {
    return stateFlow.updateAndGet { currentState ->
      if (updateCondition(currentState)) {
        newState
      } else {
        currentState
      }
    } == newState
  }

  fun handleError(error: SingBoxServiceError) {
    stateFlow.value = SingBoxServiceState.Destroyed
    errorsFlow.tryEmit(error)
  }
}
