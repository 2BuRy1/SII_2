package commands

import Genre
import managers.ModelManager
import managers.RecommendManager
import org.apache.jena.rdf.model.Model

class Recommend(private val recommendManager: RecommendManager) : Command("/recommend") {

    override fun execute(): List<String> {
        val model: Model = ModelManager.getModel("helper.ttl")

        while (true) {
            println("Введите запрос ровно по шаблону (или 'exit' для выхода):")
            println("""Например: Мне 13 лет, мне нравятся: RPG, инди-игры""")
            val prompt = readln().trim()
            if (prompt.equals("exit", ignoreCase = true)) return emptyList()

            val (ageCat: String, genres: List<Genre>) = try {
                PromptParser.parse(prompt)
            } catch (e: IllegalArgumentException) {
                println("Ошибка: ${e.message}\nПопробуйте ещё раз.\n")
                continue
            }

            val results = recommendManager.recommend(model, ageCat, genres.map { it.iriLocal })

            if (results.isEmpty()) {
                println("Под такие параметры ничего не нашёл. Попробуйте другие жанры.\n")
            } else {
                println("Возрастная категория: $ageCat")
                println("Жанры: ${genres.joinToString { it.iriLocal }}")
                return results
            }
        }
    }
}