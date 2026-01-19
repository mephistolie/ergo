package proxy.ergo.singbox.commands.client

import io.nekohasekai.libbox.CommandClient
import io.nekohasekai.libbox.CommandClientOptions
import proxy.ergo.utils.dispose

open class SingBoxCommandClient(
  private val observedCommands: List<SingBoxCommand>,
  handler: SingBoxCommandHandler,
) {

  private var commandClient: CommandClient? = null
  private val clientHandler = SingBoxCommandHandlerSafeWrapper(handler)

  fun connect() {
    disconnect()

    val options = CommandClientOptions()
    observedCommands.forEach { command ->
      options.addCommand(command.code)
    }
    options.statusInterval = STATUS_INTERVAL

    val commandClient = CommandClient(clientHandler, options)
    commandClient.connect()

    this.commandClient = commandClient
  }

  fun disconnect() {
    commandClient?.dispose(CommandClient::refnum) {
      disconnect()
      commandClient = null
    }
  }

  private companion object {

    private const val STATUS_INTERVAL: Long = 1 * 1000 * 1000 * 1000
  }
}
