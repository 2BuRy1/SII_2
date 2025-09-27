package commands

class Exit: Command("/exit") {
    override fun execute(): List<String> {
        print("Have a good day!")
        System.exit(0)
        return emptyList()
    }
}