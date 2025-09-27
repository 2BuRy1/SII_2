object PromptParser {
    private val STRICT_RE = Regex("""^Мне\s+(\d{1,3})\s+лет,\s*мне\s+нравятся:\s*(.+)$""")

    fun parse(prompt: String): Pair<String, List<Genre>> {
        val m = STRICT_RE.matchEntire(prompt)
            ?: throw IllegalArgumentException("""Фраза должна точно соответствовать примеру: "Мне 13 лет, мне нравятся: RPG, инди-игры"""")

        val ageNum = m.groupValues[1].toIntOrNull()
            ?: throw IllegalArgumentException("Не удалось распознать возраст")

        val ageCat = normalize(AgeCategory.fromAge(ageNum))

        val genresPart = m.groupValues[2]
        val genres = genresPart.split(",")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { token -> Genre.parseToken(token) ?: throw IllegalArgumentException("""Неизвестный жанр: "$token"""") }
            .distinct()

        require(genres.isNotEmpty()) { "Укажите хотя бы один жанр после двоеточия" }

        return ageCat to genres
    }

    private fun normalize(ageCategory: AgeCategory) = when (ageCategory) {
        AgeCategory.ADULT -> "Adult"
        AgeCategory.CHILD -> "Child"
        AgeCategory.TEEN  -> "Teen"
        else              -> "Teen"
    }
}