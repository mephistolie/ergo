package proxy.ergo.coroutines

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

class AppDispatchers(
  val main: CoroutineDispatcher = Dispatchers.Main,
  val mainImmediate: CoroutineDispatcher = Dispatchers.Main.immediate,
  val default: CoroutineDispatcher = Dispatchers.Default,
  val io: CoroutineDispatcher = Dispatchers.IO,
  val unconfined: CoroutineDispatcher = Dispatchers.Unconfined,
)
