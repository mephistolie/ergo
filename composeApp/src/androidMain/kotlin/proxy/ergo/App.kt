package proxy.ergo

import android.content.Intent
import android.net.VpnService
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import org.jetbrains.compose.ui.tooling.preview.Preview

import proxy.ergo.singbox.data.models.SingBoxServiceState
import proxy.ergo.singbox.service.SingBoxServiceVpn
import proxy.ergo.utils.IntentAction

@Composable
@Preview
fun App(
  vpnState: SingBoxServiceState,
  requestPermissions: (Intent) -> Unit,
) {
  MaterialTheme {
    var showContent by remember { mutableStateOf(false) }
    Column(
      modifier = Modifier
        .background(MaterialTheme.colorScheme.primaryContainer)
        .safeContentPadding()
        .fillMaxSize(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      val context = LocalContext.current

      Button(
        enabled = when (vpnState) {
          SingBoxServiceState.Starting,
          SingBoxServiceState.Stopped,
          SingBoxServiceState.Stopping -> false

          SingBoxServiceState.Destroyed,
          SingBoxServiceState.Active,
          SingBoxServiceState.Idle -> true
        },

        onClick = {
          try {
            val intent = VpnService.prepare(context as MainActivity)
            if (intent != null) {
              requestPermissions(intent)
            } else {
              val intent = Intent(context, SingBoxServiceVpn::class.java)
              when (vpnState) {
                SingBoxServiceState.Destroyed -> {
                  context.startForegroundService(intent)
                }


                is SingBoxServiceState.Created,
                is SingBoxServiceState.Started -> {
                  intent.action = IntentAction.STOP_SERVICE
                  context.startService(intent)
                }
              }
            }
          } catch (e: Exception) {

          }


        },
      ) {
        Text(
          when (vpnState) {
            SingBoxServiceState.Destroyed,
            SingBoxServiceState.Starting -> "Start"

            SingBoxServiceState.Stopped,
            SingBoxServiceState.Stopping,
            SingBoxServiceState.Active,
            SingBoxServiceState.Idle -> "Stop"
          }
        )
      }

      Text(
        when (vpnState) {
          SingBoxServiceState.Starting -> "Starting"
          SingBoxServiceState.Stopped -> "Stopped"
          SingBoxServiceState.Stopping -> "Stopping"

          SingBoxServiceState.Destroyed -> "Destroyed"
          SingBoxServiceState.Active -> "Active"
          SingBoxServiceState.Idle -> "Idle"
        }
      )
    }
  }
}
