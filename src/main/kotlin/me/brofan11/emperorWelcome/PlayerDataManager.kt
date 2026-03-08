package me.brofan11.emperorWelcome

import org.bukkit.configuration.file.YamlConfiguration
import java.io.File
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class PlayerDataManager(private val plugin: EmperorWelcome) {

    private val dataFile: File = File(plugin.dataFolder, "playerdata.yml")
    private val prefixes = ConcurrentHashMap<UUID, String>()
    private val suffixes = ConcurrentHashMap<UUID, String>()

    fun load() {
        prefixes.clear()
        suffixes.clear()
        if (!dataFile.exists()) return
        val yaml = YamlConfiguration.loadConfiguration(dataFile)
        val players = yaml.getConfigurationSection("players") ?: return
        for (key in players.getKeys(false)) {
            val uuid = try { UUID.fromString(key) } catch (_: IllegalArgumentException) { continue }
            val section = players.getConfigurationSection(key) ?: continue
            section.getString("prefix")?.let { prefixes[uuid] = it }
            section.getString("suffix")?.let { suffixes[uuid] = it }
        }
    }

    fun save() {
        val yaml = YamlConfiguration()
        val allUUIDs = prefixes.keys + suffixes.keys
        for (uuid in allUUIDs) {
            val prefix = prefixes[uuid]
            val suffix = suffixes[uuid]
            if (prefix != null) yaml.set("players.$uuid.prefix", prefix)
            if (suffix != null) yaml.set("players.$uuid.suffix", suffix)
        }
        yaml.save(dataFile)
    }

    fun getPrefix(uuid: UUID): String = prefixes[uuid] ?: ""

    fun getSuffix(uuid: UUID): String = suffixes[uuid] ?: ""

    fun setPrefix(uuid: UUID, prefix: String) {
        if (prefix.isEmpty()) {
            prefixes.remove(uuid)
        } else {
            prefixes[uuid] = prefix
        }
        save()
    }

    fun setSuffix(uuid: UUID, suffix: String) {
        if (suffix.isEmpty()) {
            suffixes.remove(uuid)
        } else {
            suffixes[uuid] = suffix
        }
        save()
    }

    fun reset(uuid: UUID) {
        prefixes.remove(uuid)
        suffixes.remove(uuid)
        save()
    }
}
