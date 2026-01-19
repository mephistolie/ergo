package proxy.ergo.singbox

import android.net.DnsResolver
import android.net.Network
import android.os.Build
import android.os.CancellationSignal
import android.system.ErrnoException
import androidx.annotation.RequiresApi
import io.nekohasekai.libbox.ExchangeContext
import io.nekohasekai.libbox.LocalDNSTransport
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asExecutor
import proxy.ergo.android.ConnectionRepository
import java.net.InetAddress
import java.net.UnknownHostException

class SingBoxDnsResolver(
  private val connectionRepository: ConnectionRepository,
) : LocalDNSTransport {

  override fun raw(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q

  @RequiresApi(Build.VERSION_CODES.Q)
  override fun exchange(
    ctx: ExchangeContext,
    message: ByteArray,
  ) {
    val activeNetwork = getActiveNetwork() ?: return

    val signal = CancellationSignal()
    ctx.onCancel(signal::cancel)

    DnsResolver.getInstance().rawQuery(
      activeNetwork,
      message,
      DnsResolver.FLAG_NO_RETRY,
      Dispatchers.IO.asExecutor(),
      signal,
      ctx.dnsResolverCallback(ExchangeContext::rawSuccess),
    )
  }

  override fun lookup(
    ctx: ExchangeContext,
    network: String,
    domain: String,
  ) {
    val activeNetwork = getActiveNetwork() ?: return

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

      val signal = CancellationSignal()
      ctx.onCancel(signal::cancel)

      val callback = ctx.dnsResolverCallback<List<InetAddress?>> { addresses ->
        ctx.success(addresses.stringList)
      }

      val queryType = network.queryType()

      if (queryType != null) {
        DnsResolver.getInstance().query(
          activeNetwork,
          domain,
          queryType,
          DnsResolver.FLAG_NO_RETRY,
          Dispatchers.IO.asExecutor(),
          signal,
          callback,
        )
      } else {
        DnsResolver.getInstance().query(
          activeNetwork,
          domain,
          DnsResolver.FLAG_NO_RETRY,
          Dispatchers.IO.asExecutor(),
          signal,
          callback,
        )
      }
    } else {
      runCatching { activeNetwork.getAllByName(domain) }
        .onSuccess { addresses ->
          ctx.success(addresses.toList().stringList)
        }
        .onFailure { e ->
          when (e) {
            is UnknownHostException -> ctx.errorCode(RCODE_NXDOMAIN)
            else -> throw e
          }
        }
    }
  }

  private fun getActiveNetwork(): Network? =
    connectionRepository.connectionState.value.activeNetwork

  private fun <T : Any> ExchangeContext.dnsResolverCallback(
    onSuccess: ExchangeContext.(T) -> Unit
  ): DnsResolver.Callback<T> = object : DnsResolver.Callback<T> {

    override fun onAnswer(answer: T, rcode: Int) {
      when (rcode) {
        RCODE_NOERROR -> onSuccess(answer)
        else -> errorCode(rcode)
      }
    }

    override fun onError(error: DnsResolver.DnsException) {
      val cause = error.cause
      if (cause !is ErrnoException) return
      errnoCode(cause.errno)
    }
  }

  private fun String.queryType(): Int? = when {
    endsWith("4") -> DnsResolver.TYPE_A
    endsWith("6") -> DnsResolver.TYPE_AAAA
    else -> null
  }

  private val Iterable<InetAddress?>.stringList: String
    get() = mapNotNull { address -> address?.hostAddress }
      .joinToString("\n")

  private companion object {

    private const val RCODE_NOERROR = 0
    private const val RCODE_NXDOMAIN = 3
  }
}
