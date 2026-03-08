package me.brofan11.emperorWelcome

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.plugin.java.JavaPlugin

class EmperorWelcome : JavaPlugin() {

    companion object {
        lateinit var instance: EmperorWelcome
            private set

        val PLUGIN_PREFIX: Component = MiniMessage.miniMessage().deserialize(
            "<dark_gray>[<gradient:#EA1854:#D14967:#B87A7A>ᴇᴍᴘᴇʀᴏʀᴡᴇʟᴄᴏᴍᴇ</gradient><dark_gray>] "
        )
    }

    lateinit var playerData: PlayerDataManager
        private set

    override fun onEnable() {
        instance = this
        saveDefaultConfig()

        playerData = PlayerDataManager(this)
        playerData.load()

        val command = getCommand("welcome")
        val welcomeCommand = WelcomeCommand(this)
        command?.setExecutor(welcomeCommand)
        command?.tabCompleter = welcomeCommand

        server.pluginManager.registerEvents(JoinListener(this), this)

        if (config.getBoolean("update-checker", true)) {
            UpdateChecker(this, config.getInt("spigot-resource-id", 0)).checkForUpdate()
        }

        logger.info("EmperorWelcome enabled!")
    }

    override fun onDisable() {
        logger.info("EmperorWelcome disabled!")
    }

    fun reloadPlugin() {
        reloadConfig()
        playerData.load()
    }

    fun parseMessage(raw: String): Component {
        val miniMessageText = ColorUtil.convertToMiniMessage(raw)
        return MiniMessage.miniMessage().deserialize(miniMessageText)
    }
}
