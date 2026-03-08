package me.brofan11.emperorWelcome

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.command.TabCompleter
import org.bukkit.entity.Player

class WelcomeCommand(private val plugin: EmperorWelcome) : CommandExecutor, TabCompleter {

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (args.isEmpty()) {
            sendUsage(sender, label)
            return true
        }

        when (args[0].lowercase()) {
            "setprefix" -> {
                if (sender !is Player) {
                    sender.sendMessage(EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Only players can use this command!", NamedTextColor.RED)
                    ))
                    return true
                }
                if (!sender.hasPermission("emperorwelcome.use")) {
                    noPermission(sender)
                    return true
                }
                if (args.size < 2) {
                    sender.sendMessage(
                        EmperorWelcome.PLUGIN_PREFIX.append(
                            Component.text("Usage: /$label setprefix <text>", NamedTextColor.RED)
                        )
                    )
                    return true
                }
                val prefix = args.drop(1).joinToString(" ")
                plugin.playerData.setPrefix(sender.uniqueId, prefix)
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Your welcome prefix has been set!", NamedTextColor.GREEN)
                    )
                )
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Preview: ", NamedTextColor.GRAY)
                    ).append(buildPreview(sender))
                )
            }
            "setsuffix" -> {
                if (sender !is Player) {
                    sender.sendMessage(EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Only players can use this command!", NamedTextColor.RED)
                    ))
                    return true
                }
                if (!sender.hasPermission("emperorwelcome.use")) {
                    noPermission(sender)
                    return true
                }
                if (args.size < 2) {
                    sender.sendMessage(
                        EmperorWelcome.PLUGIN_PREFIX.append(
                            Component.text("Usage: /$label setsuffix <text>", NamedTextColor.RED)
                        )
                    )
                    return true
                }
                val suffix = args.drop(1).joinToString(" ")
                plugin.playerData.setSuffix(sender.uniqueId, suffix)
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Your welcome suffix has been set!", NamedTextColor.GREEN)
                    )
                )
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Preview: ", NamedTextColor.GRAY)
                    ).append(buildPreview(sender))
                )
            }
            "preview" -> {
                if (sender !is Player) {
                    sender.sendMessage(EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Only players can use this command!", NamedTextColor.RED)
                    ))
                    return true
                }
                if (!sender.hasPermission("emperorwelcome.use")) {
                    noPermission(sender)
                    return true
                }
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Preview: ", NamedTextColor.GRAY)
                    ).append(buildPreview(sender))
                )
            }
            "reset" -> {
                if (sender !is Player) {
                    sender.sendMessage(EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Only players can use this command!", NamedTextColor.RED)
                    ))
                    return true
                }
                if (!sender.hasPermission("emperorwelcome.use")) {
                    noPermission(sender)
                    return true
                }
                plugin.playerData.reset(sender.uniqueId)
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Your welcome message has been reset!", NamedTextColor.GREEN)
                    )
                )
            }
            "reload" -> {
                if (!sender.hasPermission("emperorwelcome.admin")) {
                    noPermission(sender)
                    return true
                }
                plugin.reloadPlugin()
                sender.sendMessage(
                    EmperorWelcome.PLUGIN_PREFIX.append(
                        Component.text("Config and player data reloaded!", NamedTextColor.GREEN)
                    )
                )
            }
            else -> sendUsage(sender, label)
        }
        return true
    }

    private fun buildPreview(player: Player): Component {
        val prefix = plugin.playerData.getPrefix(player.uniqueId)
        val suffix = plugin.playerData.getSuffix(player.uniqueId)
        var result = Component.empty()

        if (prefix.isNotEmpty()) {
            result = result.append(plugin.parseMessage(prefix))
                .append(Component.text(" "))
        }

        result = result.append(player.displayName())

        if (suffix.isNotEmpty()) {
            result = result.append(Component.text(" "))
                .append(plugin.parseMessage(suffix))
        }

        return result
    }

    private fun noPermission(sender: CommandSender) {
        sender.sendMessage(
            EmperorWelcome.PLUGIN_PREFIX.append(
                Component.text("You don't have permission to do this!", NamedTextColor.RED)
            )
        )
    }

    private fun sendUsage(sender: CommandSender, label: String) {
        sender.sendMessage(
            EmperorWelcome.PLUGIN_PREFIX.append(
                Component.text("Commands:", NamedTextColor.YELLOW)
            )
        )
        sender.sendMessage(
            Component.text("  /$label setprefix <text>", NamedTextColor.GRAY)
                .append(Component.text(" - Set your welcome prefix", NamedTextColor.DARK_GRAY))
        )
        sender.sendMessage(
            Component.text("  /$label setsuffix <text>", NamedTextColor.GRAY)
                .append(Component.text(" - Set your welcome suffix", NamedTextColor.DARK_GRAY))
        )
        sender.sendMessage(
            Component.text("  /$label preview", NamedTextColor.GRAY)
                .append(Component.text(" - Preview your welcome message", NamedTextColor.DARK_GRAY))
        )
        sender.sendMessage(
            Component.text("  /$label reset", NamedTextColor.GRAY)
                .append(Component.text(" - Reset your welcome message", NamedTextColor.DARK_GRAY))
        )
        sender.sendMessage(
            Component.text("  /$label reload", NamedTextColor.GRAY)
                .append(Component.text(" - Reload the config (admin)", NamedTextColor.DARK_GRAY))
        )
    }

    override fun onTabComplete(
        sender: CommandSender,
        command: Command,
        alias: String,
        args: Array<out String>
    ): List<String> {
        if (args.size == 1) {
            val subcommands = mutableListOf("setprefix", "setsuffix", "preview", "reset")
            if (sender.hasPermission("emperorwelcome.admin")) {
                subcommands.add("reload")
            }
            return subcommands.filter { it.startsWith(args[0].lowercase()) }
        }
        return emptyList()
    }
}
