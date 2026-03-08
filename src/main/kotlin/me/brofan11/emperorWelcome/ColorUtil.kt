package me.brofan11.emperorWelcome

object ColorUtil {

    private val LEGACY_HEX_PATTERN = Regex("&#([0-9a-fA-F]{6})")
    private val SECTION_HEX_PATTERN = Regex("§x(§[0-9a-fA-F]){6}")
    private val AMPERSAND_X_HEX_PATTERN = Regex("&x(&[0-9a-fA-F]){6}")

    private val LEGACY_COLOR_MAP = mapOf(
        '0' to "<black>", '1' to "<dark_blue>", '2' to "<dark_green>",
        '3' to "<dark_aqua>", '4' to "<dark_red>", '5' to "<dark_purple>",
        '6' to "<gold>", '7' to "<gray>", '8' to "<dark_gray>",
        '9' to "<blue>", 'a' to "<green>", 'b' to "<aqua>",
        'c' to "<red>", 'd' to "<light_purple>", 'e' to "<yellow>",
        'f' to "<white>"
    )

    private val LEGACY_FORMAT_MAP = mapOf(
        'l' to "<bold>", 'o' to "<italic>", 'n' to "<underlined>",
        'm' to "<strikethrough>", 'k' to "<obfuscated>", 'r' to "<reset>"
    )

    fun convertToMiniMessage(input: String): String {
        var result = input

        // Convert &#RRGGBB → <#RRGGBB>
        result = LEGACY_HEX_PATTERN.replace(result) { "<#${it.groupValues[1]}>" }

        // Convert §x§R§R§G§G§B§B → <#RRGGBB>
        result = SECTION_HEX_PATTERN.replace(result) { match ->
            val hex = match.value.replace("§", "").drop(1)
            "<#$hex>"
        }

        // Convert &x&R&R&G&G&B&B → <#RRGGBB>
        result = AMPERSAND_X_HEX_PATTERN.replace(result) { match ->
            val hex = match.value.replace("&", "").drop(1)
            "<#$hex>"
        }

        // Convert legacy § and & color/format codes
        result = convertLegacyCodes(result, '§')
        result = convertLegacyCodes(result, '&')

        return result
    }

    private fun convertLegacyCodes(input: String, prefix: Char): String {
        var result = input
        for ((code, replacement) in LEGACY_COLOR_MAP + LEGACY_FORMAT_MAP) {
            result = result.replace("$prefix$code", replacement, ignoreCase = true)
        }
        return result
    }
}
