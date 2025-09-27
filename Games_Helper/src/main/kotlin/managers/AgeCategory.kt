

enum class AgeCategory {
    CHILD, TEEN, ADULT;

    companion object {
        fun fromAge(age: Int): AgeCategory {
            require(age >= 0) { "Возраст не может быть отрицательным" }
            return when {
                age <= 11 -> CHILD
                age <= 16 -> TEEN
                else -> ADULT
            }
        }
    }
}