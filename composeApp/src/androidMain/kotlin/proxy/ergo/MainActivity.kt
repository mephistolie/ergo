package proxy.ergo

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import proxy.ergo.singbox.data.SingBoxStatusRepository
import proxy.ergo.singbox.data.models.SingBoxServiceState
import proxy.ergo.singbox.service.SingBoxServiceVpn

class MainActivity : ComponentActivity(), KoinComponent {

  private val singBoxStatusRepository: SingBoxStatusRepository by inject()

  private val prepareLauncher =
    registerForActivityResult(
      ActivityResultContracts.StartActivityForResult(),
    ) { result ->
      if (result.resultCode == RESULT_OK) {
        val intent = Intent(this, SingBoxServiceVpn::class.java)
        startForegroundService(intent)
      } else {
//        onServiceAlert(Alert.RequestVPNPermission, null)
      }
    }

  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge()
    super.onCreate(savedInstanceState)

    setContent {
      val state = singBoxStatusRepository.stateFlow.collectAsState()
      App(
        vpnState = state.value,
        requestPermissions = { prepareLauncher.launch(it) },
      )
    }
  }
}

@Preview
@Composable
fun AppAndroidPreview() {
  App(
    vpnState = SingBoxServiceState.Active,
    requestPermissions = {},
  )
}
