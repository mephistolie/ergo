package proxy.ergo.utils

import io.nekohasekai.libbox.StringIterator

fun StringIterator.toList(): List<String> = buildList {
  while (hasNext()) {
    add(next())
  }
}
