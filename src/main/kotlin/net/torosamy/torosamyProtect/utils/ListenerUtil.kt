package net.torosamy.torosamyProtect.utils

import net.torosamy.torosamyProtect.TorosamyProtect
import net.torosamy.torosamyProtect.listener.*

object ListenerUtil {
    fun registerListener() {
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(PreventInteractListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(FarmProtectionListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(ChangeSpawnerListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(BreakBlockListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(PlaceBlockListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(ExplosionProtectListener(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(PreventSculkCatalyst(),TorosamyProtect.getInstance())
        TorosamyProtect.getInstance().server.pluginManager.registerEvents(PreventCraftListener(),TorosamyProtect.getInstance())
    }
}