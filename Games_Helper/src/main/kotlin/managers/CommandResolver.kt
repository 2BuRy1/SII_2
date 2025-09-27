package managers

import commands.Command
import commands.Exit
import commands.Recommend

class CommandResolver {

    fun resolve(recommendManager: RecommendManager, prompt:String): Command{
        return when(prompt){
            "exit" -> Exit()
            else -> Recommend(recommendManager)
        }
    }
}