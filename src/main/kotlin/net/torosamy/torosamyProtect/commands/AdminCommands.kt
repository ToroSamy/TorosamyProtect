package net.torosamy.torosamyProtect.commands

import net.torosamy.torosamyCore.utils.MessageUtil
import net.torosamy.torosamyProtect.TorosamyProtect
import net.torosamy.torosamyProtect.api.TorosamyProtectAPI
import net.torosamy.torosamyProtect.utils.ConfigUtil
import org.bukkit.Bukkit
import org.bukkit.GameRule
import org.bukkit.Registry
import org.bukkit.command.CommandSender
import org.incendo.cloud.annotations.Argument
import org.incendo.cloud.annotations.Command
import org.incendo.cloud.annotations.CommandDescription
import org.incendo.cloud.annotations.Permission
import org.incendo.cloud.annotations.suggestion.Suggestions
import org.incendo.cloud.context.CommandContext
import org.incendo.cloud.context.CommandInput

class AdminCommands {
    @Command(value = "tsp reload")
    @Permission("torosamyProtect.admin")
    @CommandDescription("重载TorosamyProtect配置文件")
    fun reloadConfig(sender: CommandSender) {
        ConfigUtil.reloadConfig()
        TorosamyProtectAPI.loadWorlds()
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.reloadMessage))
    }

    @Command(value = "tsp gamerule numeric lookup <world>")
    @Permission("torosamyProtect.admin")
    @CommandDescription("查看指定世界的数字类型规则")
    fun lookupNumericGameRule(sender: CommandSender, @Argument(value = "world", suggestions = "world") worldName: String) {
        val world = Bukkit.getWorld(worldName)

        if (world == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notFoundWorld))
            return
        }

        for (rule in Registry.GAME_RULE) {
            if (rule.type != Integer::class.java) continue

            @Suppress("UNCHECKED_CAST")
            val intRule = rule as GameRule<Int>

            val value: Int = try {
                world.getGameRuleValue(intRule)
            } catch (e: IllegalArgumentException) {
                continue
            }


            sender.sendMessage("${rule.key.value()} = $value")
        }
    }

    @Command(value = "tsp gamerule boolean lookup <world>")
    @Permission("torosamyProtect.admin")
    @CommandDescription("查看指定世界的布尔类型规则")
    fun lookupBooleanGameRule(sender: CommandSender, @Argument(value = "world", suggestions = "world") worldName: String) {
        val world = Bukkit.getWorld(worldName)

        if (world == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notFoundWorld))
            return
        }

        for (rule in Registry.GAME_RULE) {
            if (rule.type != Boolean::class.javaObjectType) continue

            @Suppress("UNCHECKED_CAST")
            val booleanRule = rule as GameRule<Boolean>
            val value: Boolean = try {
                world.getGameRuleValue(booleanRule)
            } catch (e: IllegalArgumentException) {
                continue
            }
            sender.sendMessage("${rule.key.value()} = $value")
        }
    }

    @Suggestions("world")
    fun suggestWorlds(context: CommandContext<CommandSender>, input: CommandInput): List<String> {
        val result = arrayListOf<String>()
        for (world in Bukkit.getWorlds()) {
            result.add(world.name)
        }
        return result
    }
}