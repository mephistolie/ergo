package proxy.ergo

import io.nekohasekai.libbox.Libbox

class Greeting {

  private val platform = getPlatform()

  fun greet(): String {
    return "sing-box version: ${Libbox.version()}"
  }
}