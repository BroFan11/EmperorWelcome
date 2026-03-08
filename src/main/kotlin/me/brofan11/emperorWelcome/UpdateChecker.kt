package me.brofan11.emperorWelcome

import org.bukkit.Bukkit
import java.io.InputStreamReader
import java.net.URI

class UpdateChecker(private val plugin: EmperorWelcome, private val resourceId: Int) {

    fun checkForUpdate() {
        if (resourceId <= 0) return
        Bukkit.getScheduler().runTaskAsynchronously(plugin, Runnable {
            try {
                val url = URI("https://api.spigotmc.org/legacy/update.php?resource=$resourceId").toURL()
                val connection = url.openConnection()
                connection.connectTimeout = 5000
                connection.readTimeout = 5000
                val latestVersion = InputStreamReader(connection.getInputStream()).use { it.readText().trim() }
                val currentVersion = plugin.pluginMeta.version

                if (latestVersion != currentVersion) {
                    plugin.logger.info("A new version is available: v$latestVersion (you are running v$currentVersion)")
                    plugin.logger.info("Download it at: https://www.spigotmc.org/resources/$resourceId/")
                } else {
                    plugin.logger.info("You are running the latest version (v$currentVersion)")
                }
            } catch (e: Exception) {
                plugin.logger.warning("Could not check for updates: ${e.message}")
            }
        })
    }
}
