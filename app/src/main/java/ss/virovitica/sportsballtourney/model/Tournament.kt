package ss.virovitica.sportsballtourney.model

import java.util.*

class Tournament(val name: String) {
    constructor(): this("NAME_ERROR")

    companion object {
        private const val TOURNAMENT_SIZE = 16
    }
    //members
    val teamIDs: MutableList<String> = LinkedList()
    val matchIDs: MutableList<String> = LinkedList()
    var started = false
        private set

    //functions

    fun startTournament(): Boolean {
        if(teamIDs.size != TOURNAMENT_SIZE) return false
        started = true
        return true
    }

    fun addTeam(team: Team): Boolean {
        if(started) return false
        return teamIDs.add(team.teamID)
    }

    fun addMatch(match: Match): Boolean {
        //if(started) return false //TODO: what should this be?
        return matchIDs.add(match.matchID)
    }
}