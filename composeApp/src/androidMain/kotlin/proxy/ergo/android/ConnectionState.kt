package proxy.ergo.android

import android.net.Network

data class ConnectionState(
  val availableNetworks: Set<Network>,
  val activeNetwork: Network?,
)
