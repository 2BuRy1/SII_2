package commands

abstract class Command(private val name: String) {
    abstract fun execute(): List<String>
}