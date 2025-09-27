

enum class Genre(
    val iriLocal: String,
    val aliases: Set<String>
) {
    RPG("RPG", setOf("rpg", "рпг")),
    ADVENTURE("ADVENTURE", setOf("adventure", "приключения", "приключенческие", "приключенческие игры")),
    INDIE("INDIE", setOf("indie", "инди", "инди-игры", "инди игры")),
    SHOOTER("SHOOTER", setOf("shooter", "шутер", "fps")),
    STRATEGY("STRATEGY", setOf("strategy", "стратегия", "стратегии")),
    SPORTS("SPORTS", setOf("sports", "спорт", "спортивные")),
    PUZZLE("PUZZLE", setOf("puzzle", "головоломка", "головоломки")),
    RACING("RACING", setOf("racing", "гонки", "гоночные"));

    companion object {
        fun parseToken(token: String): Genre? {
            val t = token.trim().lowercase()
            return entries.firstOrNull { g ->
                g.aliases.any { it == t } ||
                        g.name.equals(token.trim(), ignoreCase = true) ||
                        g.iriLocal.equals(token.trim(), ignoreCase = true)
            }
        }
    }
}