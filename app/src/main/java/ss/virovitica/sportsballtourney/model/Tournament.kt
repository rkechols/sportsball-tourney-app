package ss.virovitica.sportsballtourney.model

import ss.virovitica.sportsballtourney.model.User.Companion.ANONYMOUS
import java.util.*

class Tournament(val name: String) {
    constructor(): this("NAME_ERROR")

    companion object {
        private const val TOURNAMENT_SIZE = 16
    }
    //members
    val id = UUID.randomUUID().toString()
    val teamIDs: MutableList<String> = LinkedList()
    val matchIDs: MutableList<String> = LinkedList()
    val managers: MutableList<User> = LinkedList()
    var started = false
        private set
    var finished = false
        private set

    //functions

    fun startTournament(): Boolean {
        if(teamIDs.size != TOURNAMENT_SIZE) return false
        started = true
        return true
    }

    fun addTeam(team: Team): Boolean {
        if(started) return false
        for(teamID in teamIDs) {
            if(teamID == team.teamID) return false
        }
        teamIDs.add(team.teamID)
        return true
    }

    fun addMatch(match: Match): Boolean {
        for(matchID in matchIDs) {
            //TODO: do we want more criteria for checking if we're allowed to add a match?
            if(matchID == match.matchID) return false
        }
        matchIDs.add(match.matchID)
        return true
    }

    fun addManager(managerID: String, managerName: String, detail: String): Boolean {
        for (user in managers) {
            if (user.userID == managerID) return false
        }
        managers.add(User(managerID, managerName, detail))
        return true
    }
}