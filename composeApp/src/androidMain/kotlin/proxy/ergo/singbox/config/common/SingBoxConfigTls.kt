@file:Suppress("unused")

package proxy.ergo.singbox.config.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * TLS configuration sealed interface.
 */
@Serializable
sealed interface SingBoxConfigTls {

  val enabled: Boolean?

  val serverName: String?

  val alpn: List<String>?

  val minVersion: Version?

  val maxVersion: Version?

  val cipherSuites: List<CipherSuite>?

  val curvePreferences: List<Curve>?

  val certificate: List<String>?

  val certificatePath: String?

  val clientCertificate: List<String>?

  val clientCertificatePath: String?

  /**
   * TLS configuration for inbound connections.
   */
  @Serializable
  data class Inbound(
    @SerialName("enabled")
    override val enabled: Boolean? = null,

    @SerialName("server_name")
    override val serverName: String? = null,

    @SerialName("alpn")
    override val alpn: List<String>? = null,

    @SerialName("min_version")
    override val minVersion: Version? = null,

    @SerialName("max_version")
    override val maxVersion: Version? = null,

    @SerialName("cipher_suites")
    override val cipherSuites: List<CipherSuite>? = null,

    @SerialName("curve_preferences")
    override val curvePreferences: List<Curve>? = null,

    @SerialName("certificate")
    override val certificate: List<String>? = null,

    @SerialName("certificate_path")
    override val certificatePath: String? = null,

    @SerialName("client_authentication")
    val clientAuthentication: ClientAuthentication? = null,

    @SerialName("client_certificate")
    override val clientCertificate: List<String>? = null,

    @SerialName("client_certificate_path")
    override val clientCertificatePath: String? = null,

    @SerialName("client_certificate_public_key_sha256")
    val clientCertificatePublicKeySha256: List<String>? = null,

    @SerialName("key")
    val key: List<String>? = null,

    @SerialName("key_path")
    val keyPath: String? = null,

    @SerialName("kernel_tx")
    val kernelTx: String? = null,

    @SerialName("kernel_rx")
    val kernelRx: String? = null,

    @SerialName("acme")
    val acme: Acme? = null,

    @SerialName("ech")
    val ech: Ech? = null,

    @SerialName("reality")
    val reality: Reality? = null,
  ) : SingBoxConfigTls {

    @Serializable
    data class Acme(

      @SerialName("domain")
      val domain: List<String>? = null,

      @SerialName("data_directory")
      val dataDirectory: String? = null,

      @SerialName("default_server_name")
      val defaultServerName: String? = null,

      @SerialName("email")
      val email: String? = null,

      @SerialName("provider")
      val provider: String? = null,

      @SerialName("disable_http_challenge")
      val disableHttpChallenge: Boolean? = null,

      @SerialName("disable_tls_alpn_challenge")
      val disableTlsAlpnChallenge: Boolean? = null,

      @SerialName("alternative_http_port")
      val alternativeHttpPort: Int? = null,

      @SerialName("alternative_tls_port")
      val alternativeTlsPort: Int? = null,

      @SerialName("external_account")
      val externalAccount: ExternalAccount? = null,

      @SerialName("dns01_challenge")
      val dns01Challenge: Map<String, JsonElement>? = null,
    ) {

      @Serializable
      data class ExternalAccount(
        @SerialName("key_id")
        val keyId: String? = null,
        @SerialName("mac_key")
        val macKey: String? = null,
      )
    }

    @Serializable
    data class Ech(

      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("key")
      val key: List<String>? = null,

      @SerialName("key_path")
      val keyPath: String? = null,
    )

    @Serializable
    enum class ClientAuthentication {

      @SerialName("no")
      No,

      @SerialName("request")
      Request,

      @SerialName("require-any")
      RequireAny,

      @SerialName("verify-if-given")
      VerifyClientIfGiven,

      @SerialName("require-and-verify")
      RequireAndVerify,
    }

    @Serializable
    data class Reality(

      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("handshake")
      val handshake: SingBoxConfigHandshake,

      @SerialName("private_key")
      val privateKey: String? = null,

      @SerialName("short_id")
      val shortId: String? = null,

      @SerialName("max_time_difference")
      val maxTimeDifference: String? = null,
    )
  }

  /**
   * TLS configuration for outbound connections.
   */
  @Serializable
  data class Outbound(

    @SerialName("enabled")
    override val enabled: Boolean? = null,

    @SerialName("disable_sni")
    val disableSni: Boolean? = null,

    @SerialName("server_name")
    override val serverName: String? = null,

    @SerialName("insecure")
    val insecure: Boolean? = null,

    @SerialName("alpn")
    override val alpn: List<String>? = null,

    @SerialName("min_version")
    override val minVersion: Version? = null,

    @SerialName("max_version")
    override val maxVersion: Version? = null,

    @SerialName("cipher_suites")
    override val cipherSuites: List<CipherSuite>? = null,

    @SerialName("curve_preferences")
    override val curvePreferences: List<Curve>? = null,

    @SerialName("certificate")
    override val certificate: List<String>? = null,

    @SerialName("certificate_path")
    override val certificatePath: String? = null,

    @SerialName("client_certificate")
    override val clientCertificate: List<String>? = null,

    @SerialName("client_certificate_path")
    override val clientCertificatePath: String? = null,

    @SerialName("certificate_public_key_sha256")
    val certificatePublicKeySha256: List<String>? = null,

    @SerialName("client_key")
    val clientKey: List<String>? = null,

    @SerialName("client_key_path")
    val clientKeyPath: String? = null,

    @SerialName("fragment")
    val fragment: Fragment? = null,

    @SerialName("record_fragment")
    val recordFragment: String? = null,

    @SerialName("ech")
    val ech: Ech? = null,

    @SerialName("utls")
    val utls: Utls? = null,

    @SerialName("reality")
    val reality: Reality? = null,
  ) : SingBoxConfigTls {

    @Serializable
    data class Fragment(
      @SerialName("enabled")
      val enabled: Boolean? = null,
      @SerialName("fragment_fallback_delay")
      val fragmentFallbackDelay: String? = null,
    )

    @Serializable
    data class Ech(

      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("config")
      val config: List<String>? = null,

      @SerialName("config_path")
      val configPath: String? = null,

      @SerialName("query_server_name")
      val queryServerName: String? = null,
    )

    @Serializable
    data class Utls(
      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("fingerprint")
      val fingerprint: Fingerprint? = null,
    ) {

      @Serializable
      enum class Fingerprint {

        @SerialName("chrome")
        Chrome,

        @SerialName("firefox")
        Firefox,

        @SerialName("edge")
        Edge,

        @SerialName("safari")
        Safari,

        @SerialName("360")
        Browser360,

        @SerialName("qq")
        QQ,

        @SerialName("ios")
        IOS,

        @SerialName("android")
        Android,

        @SerialName("random")
        Random,

        @SerialName("randomized")
        Randomized,
      }
    }

    @Serializable
    data class Reality(

      @SerialName("enabled")
      val enabled: Boolean? = null,

      @SerialName("public_key")
      val publicKey: String? = null,

      @SerialName("short_id")
      val shortId: String? = null,
    )
  }

  @Serializable
  enum class Version {

    @SerialName("1.0")
    V1_0,

    @SerialName("1.1")
    V1_1,

    @SerialName("1.2")
    V1_2,

    @SerialName("1.3")
    V1_3,
  }

  @Serializable
  enum class CipherSuite {

    @SerialName("TLS_RSA_WITH_AES_128_CBC_SHA")
    TlsRsaWithAes128CbcSha,

    @SerialName("TLS_RSA_WITH_AES_256_CBC_SHA")
    TlsRsaWithAes256CbcSha,

    @SerialName("TLS_RSA_WITH_AES_128_GCM_SHA256")
    TlsRsaWithAes128GcmSha256,

    @SerialName("TLS_RSA_WITH_AES_256_GCM_SHA384")
    TlsRsaWithAes256GcmSha384,

    @SerialName("TLS_AES_128_GCM_SHA256")
    TlsAes128GcmSha256,

    @SerialName("TLS_AES_256_GCM_SHA384")
    TlsAes256GcmSha384,

    @SerialName("TLS_CHACHA20_POLY1305_SHA256")
    TlsChacha20Poly1305Sha256,

    @SerialName("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA")
    TlsEcdheEcdsaWithAes128CbcSha,

    @SerialName("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA")
    TlsEcdheEcdsaWithAes256CbcSha,

    @SerialName("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA")
    TlsEcdheRsaWithAes128CbcSha,

    @SerialName("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA")
    TlsEcdheRsaWithAes256CbcSha,

    @SerialName("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256")
    TlsEcdheEcdsaWithAes128GcmSha256,

    @SerialName("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384")
    TlsEcdheEcdsaWithAes256GcmSha384,

    @SerialName("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256")
    TlsEcdheRsaWithAes128GcmSha256,

    @SerialName("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384")
    TlsEcdheRsaWithAes256GcmSha384,

    @SerialName("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256")
    TlsEcdheEcdsaWithChacha20Poly1305Sha256,

    @SerialName("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256")
    TlsEcdheRsaWithChacha20Poly1305Sha256,
  }

  @Serializable
  enum class Curve {

    @SerialName("P256")
    P256,

    @SerialName("P384")
    P384,

    @SerialName("P521")
    P521,

    @SerialName("X25519")
    X25519,

    @SerialName("X25519MLKEM768")
    X25519MLKEM768,
  }
}
