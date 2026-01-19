package proxy.ergo.settings

import android.content.Context
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toOkioPath

class IOProviderImpl(
  context: Context,
) : IOProvider {

  override val fileSystem: FileSystem
    get() = FileSystem.SYSTEM

  override val filesDir: Path = context.filesDir.toOkioPath()

  override val cacheDir: Path = context.cacheDir.toOkioPath()
}
