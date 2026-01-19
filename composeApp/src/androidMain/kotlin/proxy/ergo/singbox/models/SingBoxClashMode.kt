package proxy.ergo.singbox.models

enum class SingBoxClashMode(
  val value: String,
) {

  Direct("direct"),

  Global("global"),

  Rule("rule"),
}
