package proxy.ergo.utils

import go.Seq

inline fun <T: Seq.Proxy> T.dispose(refnum: T.() -> Int, action: T.() -> Unit) {
  runCatching { action() }
  Seq.destroyRef(refnum())
}
