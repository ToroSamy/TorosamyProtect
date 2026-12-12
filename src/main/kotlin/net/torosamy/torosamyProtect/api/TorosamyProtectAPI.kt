package net.torosamy.torosamyProtect.api

import net.torosamy.torosamyCore.api.TorosamyCoreAPI
import net.torosamy.torosamyProtect.TorosamyProtect
import net.torosamy.torosamyProtect.data.WorldConfig

object TorosamyProtectAPI {
    val worldConfigs: HashMap<String, WorldConfig> = HashMap()

    fun loadWorlds() {
        worldConfigs.clear()

        for ((worldName, value) in TorosamyCoreAPI.getConfigs(TorosamyProtect.getInstance(), listOf("worlds"))) {
            val worldConfig = WorldConfig(value)

            worldConfig.setGameRule(worldName)

            worldConfigs[worldName] = worldConfig
        }
    }

    fun getWorld(worldName: String): WorldConfig? {
        return worldConfigs[worldName]
    }
}