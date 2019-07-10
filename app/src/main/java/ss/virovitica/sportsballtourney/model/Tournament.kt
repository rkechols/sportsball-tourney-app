package ss.virovitica.sportsballtourney.model

import java.util.*

data class Tournament(val name: String) {
    constructor(): this("TOURNAMENT NAME ERROR")

    companion object {
        const val TOURNAMENT_SIZE = 16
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
    val ready: Boolean
        get() = (teamIDs.size == TOURNAMENT_SIZE)

    //functions

    fun startTournament(): Boolean {
        if(!ready) return false
        started = true
        return true
    }

    fun addTeam(team: Team): Boolean {
        if(started || teamIDs.size >= TOURNAMENT_SIZE) return false
        for(teamID in teamIDs) {
            if(teamID == team.id) return false
        }
        teamIDs.add(team.id)
        return true
    }

    fun addMatch(match: Match): Boolean {
        for(matchID in matchIDs) {
            //TODO: do we want more criteria for checking if we're allowed to add a match?
            if(matchID == match.id) return false
        }
        matchIDs.add(match.id)
        return true
    }

    fun addManager(managerID: String, managerName: String, detail: String): Boolean {
        for (user in managers) {
            if (user.id == managerID) return false
        }
        managers.add(User(managerID, managerName, detail))
        return true
    }


    //generated functions
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Tournament
        if (name != other.name) return false
        if (id != other.id) return false
        if (teamIDs != other.teamIDs) return false
        if (matchIDs != other.matchIDs) return false
        if (managers != other.managers) return false
        if (started != other.started) return false
        if (finished != other.finished) return false
        return true
    }
    override fun hashCode(): Int {
        var result = name.hashCode()
        result = 31 * result + id.hashCode()
        result = 31 * result + teamIDs.hashCode()
        result = 31 * result + matchIDs.hashCode()
        result = 31 * result + managers.hashCode()
        result = 31 * result + started.hashCode()
        result = 31 * result + finished.hashCode()
        return result
    }
}