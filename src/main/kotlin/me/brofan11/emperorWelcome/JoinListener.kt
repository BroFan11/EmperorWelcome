package me.brofan11.emperorWelcome

import net.kyori.adventure.text.Component
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

class JoinListener(private val plugin: EmperorWelcome) : Listener {

    @EventHandler
    fun onPlayerJoin(event: PlayerJoinEvent) {
        val player = event.player
        val prefix = plugin.playerData.getPrefix(player.uniqueId)
        val suffix = plugin.playerData.getSuffix(player.uniqueId)

        if (prefix.isEmpty() && suffix.isEmpty()) {
            return
        }

        var message = Component.empty()

        if (prefix.isNotEmpty()) {
            message = message.append(plugin.parseMessage(prefix))
                .append(Component.text(" "))
        }

        message = message.append(player.displayName())

        if (suffix.isNotEmpty()) {
            message = message.append(Component.text(" "))
                .append(plugin.parseMessage(suffix))
        }

        event.joinMessage(message)
    }
}
