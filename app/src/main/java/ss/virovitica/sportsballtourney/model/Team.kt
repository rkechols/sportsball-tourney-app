package ss.virovitica.sportsballtourney.model

import java.util.*
import kotlin.collections.HashSet

class Team(val name: String) {
    companion object {
        private const val MAX_TEAM_SIZE = 10
    }
    val teamID: String = UUID.randomUUID().toString()
    val players: MutableSet<String> = HashSet()

    fun addPlayer(player: Player): Boolean {
        if(players.size == MAX_TEAM_SIZE) return false
        return players.add(player.playerID)
    }
}