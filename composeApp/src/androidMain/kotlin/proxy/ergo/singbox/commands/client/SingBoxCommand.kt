package proxy.ergo.singbox.commands.client

import io.nekohasekai.libbox.Libbox.CommandClashMode
import io.nekohasekai.libbox.Libbox.CommandConnections
import io.nekohasekai.libbox.Libbox.CommandGroup
import io.nekohasekai.libbox.Libbox.CommandLog
import io.nekohasekai.libbox.Libbox.CommandStatus

sealed interface SingBoxCommand {

  val code: Int

  object Log : SingBoxCommand {

    override val code: Int = CommandLog
  }

  object Status : SingBoxCommand {

    override val code: Int = CommandStatus
  }

  object Group : SingBoxCommand {

    override val code: Int = CommandGroup
  }

  object ClashMode : SingBoxCommand {

    override val code: Int = CommandClashMode
  }

  object Connections : SingBoxCommand {

    override val code: Int = CommandConnections
  }
}
