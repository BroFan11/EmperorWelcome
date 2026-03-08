package me.brofan11.emperorWelcome

import com.google.gson.JsonParser
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

class UpdateChecker(private val plugin: JavaPlugin) {

    private val githubRepo = "BroFan11/EmperorWelcome"

    fun checkForUpdates() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, Runnable {
            try {
                val client = HttpClient.newHttpClient()
                val request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com/repos/$githubRepo/releases/latest"))
                    .header("Accept", "application/vnd.github.v3+json")
                    .header("User-Agent", "EmperorWelcome/${plugin.pluginMeta.version}")
                    .GET()
                    .build()

                val response = client.send(request, HttpResponse.BodyHandlers.ofString())
                if (response.statusCode() != 200) return@Runnable

                val json = JsonParser.parseString(response.body()).asJsonObject
                val latestTag = json.get("tag_name")?.asString?.removePrefix("v") ?: return@Runnable
                val currentVersion = plugin.pluginMeta.version

                if (isNewerVersion(latestTag, currentVersion)) {
                    plugin.logger.warning("A new version of EmperorWelcome is available: v$latestTag (current: v$currentVersion)")
                    plugin.logger.warning("Download: https://github.com/$githubRepo/releases/latest")
                } else {
                    plugin.logger.info("EmperorWelcome is up to date! (v$currentVersion)")
                }
            } catch (e: Exception) {
                plugin.logger.fine("Could not check for updates: ${e.message}")
            }
        })
    }

    private fun isNewerVersion(remote: String, local: String): Boolean {
        val remoteParts = remote.split(".").mapNotNull { it.toIntOrNull() }
        val localParts = local.split(".").mapNotNull { it.toIntOrNull() }
        for (i in 0 until maxOf(remoteParts.size, localParts.size)) {
            val r = remoteParts.getOrElse(i) { 0 }
            val l = localParts.getOrElse(i) { 0 }
            if (r > l) return true
            if (r < l) return false
        }
        return false
    }
}
