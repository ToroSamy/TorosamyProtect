package net.torosamy.torosamyProtect.utils

import net.torosamy.torosamyCore.commands.CommandManager
import net.torosamy.torosamyProtect.TorosamyProtect
import net.torosamy.torosamyProtect.commands.AdminCommands

object CommandUtil {
    private val commanderManager: CommandManager = CommandManager(TorosamyProtect.getInstance())

    val ADMIN_COMMANDS: AdminCommands = AdminCommands()

    fun registerCommand() {
        commanderManager.annotationParser.parse(ADMIN_COMMANDS)
    }
}