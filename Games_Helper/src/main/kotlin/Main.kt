import commands.Command
import managers.CommandResolver
import managers.RecommendManager

fun main() {
    val recommendManager = RecommendManager()
    val commandResolver = CommandResolver()
    var command: Command

    println("Привет! Я посоветую, во что поиграть. Вот жанры и их синонимы:")
    Genre.values().forEach { g ->
        println("$g — ${g.aliases.joinToString(", ")}")
    }
    println()

    while (true) {
        println("Нажмите Enter, чтобы продолжить, или введите 'exit' для выхода")
        val input = readln()
        if (input.equals("exit", ignoreCase = true)) break

        command = commandResolver.resolve(recommendManager, input)
        val res = command.execute()

        if (res.isNotEmpty()) {
            println("Рекомендую поиграть в:")
            res.forEach(::println)
            println()
        }
    }
}