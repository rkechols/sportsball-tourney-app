package ss.virovitica.sportsballtourney.model

import java.util.*
import kotlin.collections.ArrayList

class Team(val name: String) {
    constructor(): this("TEAM NAME ERROR")

    companion object {
        const val MAX_TEAM_SIZE = 10
    }
    //members
    val teamID: String = UUID.randomUUID().toString()
    val playerIDs: MutableList<String> = ArrayList(MAX_TEAM_SIZE)

    fun addPlayer(player: Player): Boolean {
        if(playerIDs.size == MAX_TEAM_SIZE) return false
        return playerIDs.add(player.playerID)
    }
}