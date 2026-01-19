package proxy.ergo.settings

import okio.FileSystem
import okio.Path

interface IOProvider {

  val fileSystem: FileSystem

  val filesDir: Path

  val cacheDir: Path
}
