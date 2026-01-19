package proxy.ergo.android

import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.os.Build
import android.os.Handler
import android.os.Looper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn

class ConnectionRepository(
  private val connectivityManager: ConnectivityManager,
  private val scope: CoroutineScope,
) {

  val connectionState: StateFlow<ConnectionState> = callbackFlow {
    var activeNetwork: Network? = getActiveNetwork()
    val availableNetworks = setOfNotNull(activeNetwork).toMutableSet()

    var activeNetworkCallbackRegistered = false

    fun updateState(update: () -> Unit) {
      update()
      trySend(
        element = ConnectionState(
          availableNetworks = availableNetworks.toSet(),
          activeNetwork = if (activeNetworkCallbackRegistered) {
            activeNetwork
          } else {
            getActiveNetwork()
          },
        )
      )
    }

    val availableNetworksCallback = object : ConnectivityManager.NetworkCallback() {

      override fun onAvailable(network: Network): Unit = updateState { availableNetworks.add(network) }

      override fun onLost(network: Network): Unit = updateState { availableNetworks.remove(network) }
    }

    val activeNetworkCallback = object : ConnectivityManager.NetworkCallback() {

      override fun onAvailable(network: Network): Unit = updateState { activeNetwork = network }

      override fun onCapabilitiesChanged(
        network: Network,
        networkCapabilities: NetworkCapabilities
      ): Unit = updateState { activeNetwork = network }

      override fun onLost(network: Network): Unit = updateState {
        if (activeNetwork != network) return@updateState
        activeNetwork = null
      }
    }

    val availableNetworksCallbackRegistered = registerAvailableNetworksCallback(availableNetworksCallback)
    activeNetworkCallbackRegistered = registerActiveNetworkCallback(activeNetworkCallback)

    fun unregisterCallbacks() {
      if (availableNetworksCallbackRegistered) {
        connectivityManager.unregisterNetworkCallback(availableNetworksCallback)
      }
      if (activeNetworkCallbackRegistered) {
        connectivityManager.unregisterNetworkCallback(activeNetworkCallback)
      }
    }

    if (availableNetworksCallbackRegistered || activeNetworkCallbackRegistered) {
      awaitClose { unregisterCallbacks() }
    } else {
      unregisterCallbacks()
      close()
    }
  }
    .distinctUntilChanged()
    .stateIn(
      scope = scope,
      started = SharingStarted.WhileSubscribed(
        stopTimeoutMillis = CALLBACK_TTL,
      ),
      initialValue = run {
        val activeNetwork = getActiveNetwork()
        ConnectionState(
          availableNetworks = setOfNotNull(activeNetwork),
          activeNetwork = activeNetwork,
        )
      },
    )

  private fun registerAvailableNetworksCallback(
    callback: ConnectivityManager.NetworkCallback
  ): Boolean = runCatching {
    val allNetworksRequest = NetworkRequest.Builder().build()
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
      connectivityManager.registerNetworkCallback(allNetworksRequest, callback, mainHandler)
    } else {
      connectivityManager.registerNetworkCallback(allNetworksRequest, callback)
    }
  }.isSuccess

  private fun registerActiveNetworkCallback(
    activeNetworkCallback: ConnectivityManager.NetworkCallback,
  ): Boolean = runCatching {
    val activeNetworkRequest = NetworkRequest.Builder().apply {
      addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
      addCapability(NetworkCapabilities.NET_CAPABILITY_NOT_RESTRICTED)

      if (Build.VERSION.SDK_INT == Build.VERSION_CODES.M) { // workarounds for OEM bugs
        removeCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        removeCapability(NetworkCapabilities.NET_CAPABILITY_CAPTIVE_PORTAL)
      }
    }.build()

    with(connectivityManager) {
      when (Build.VERSION.SDK_INT) {
        in Build.VERSION_CODES.S..Int.MAX_VALUE ->
          registerBestMatchingNetworkCallback(activeNetworkRequest, activeNetworkCallback, mainHandler)

        in Build.VERSION_CODES.P until Build.VERSION_CODES.S ->
          requestNetwork(activeNetworkRequest, activeNetworkCallback, mainHandler)

        in Build.VERSION_CODES.O until Build.VERSION_CODES.P ->
          registerDefaultNetworkCallback(activeNetworkCallback, mainHandler)

        in Build.VERSION_CODES.N until Build.VERSION_CODES.O ->
          registerDefaultNetworkCallback(activeNetworkCallback)

        else -> requestNetwork(activeNetworkRequest, activeNetworkCallback)
      }
    }
  }.isSuccess

  private fun getActiveNetwork(): Network? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
    connectivityManager.activeNetwork
  } else {
    @Suppress("DEPRECATION")
    connectivityManager.allNetworks.firstOrNull { network ->
      connectivityManager.getNetworkInfo(network)?.isConnected == true
    }
  }

  private companion object Companion {

    private const val CALLBACK_TTL = 5_000L

    private val mainHandler by lazy { Handler(Looper.getMainLooper()) }
  }
}
