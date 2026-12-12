package net.torosamy.torosamyProtect.utils

import net.torosamy.torosamyCore.config.Config
import net.torosamy.torosamyCore.config.ConfigFile
import net.torosamy.torosamyProtect.TorosamyProtect
import net.torosamy.torosamyProtect.config.LangConfig
import net.torosamy.torosamyProtect.config.MainConfig

object ConfigUtil {
    private val configs: ArrayList<Config> = ArrayList()

    val mainConfig: MainConfig = MainConfig()
    val langConfig: LangConfig = LangConfig()

    fun initConfig() {
        configs.clear()
        configs.add(Config(mainConfig, ConfigFile(TorosamyProtect.getInstance(),"config.yml")))
        configs.add(Config(langConfig, ConfigFile(TorosamyProtect.getInstance(),"lang.yml")))
    }

    fun reloadConfig() {
        for (config in configs) {
            config.load()
        }
    }

    fun saveConfig() {
        for (config in configs) {
            config.save()
        }
    }
}