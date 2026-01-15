@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class SingBoxConfigShadowsocksMethod {

  @SerialName("2022-blake3-aes-128-gcm")
  Blake3Aes128Gcm,

  @SerialName("2022-blake3-aes-256-gcm")
  Blake3Aes256Gcm,

  @SerialName("2022-blake3-chacha20-poly1305")
  Blake3Chacha20Poly1305,

  @SerialName("none")
  None,

  @SerialName("aes-128-gcm")
  Aes128Gcm,

  @SerialName("aes-192-gcm")
  Aes192Gcm,

  @SerialName("aes-256-gcm")
  Aes256Gcm,

  @SerialName("chacha20-ietf-poly1305")
  Chacha20IetfPoly1305,

  @SerialName("xchacha20-ietf-poly1305")
  Xchacha20IetfPoly1305,
}
