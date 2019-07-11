package ss.virovitica.sportsballtourney.model

import java.util.*
import kotlin.collections.ArrayList

data class Tournament(val name: String) {
    constructor(): this("TOURNAMENT NAME ERROR")
    companion object {
        const val TOURNAMENT_SIZE = 16
        const val NUMBER_OF_GROUPS = 4
    }

    //members
    val id = UUID.randomUUID().toString()
    val teamIDs: MutableList<String> = ArrayList(TOURNAMENT_SIZE)
    val bracketMatchIDs: MutableList<String> = ArrayList(TOURNAMENT_SIZE - 1)
    val groups: MutableList<Group> = ArrayList(NUMBER_OF_GROUPS)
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
        generateGroups()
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
        for(matchID in bracketMatchIDs) {
            //TODO: do we want more criteria for checking if we're allowed to add a match?
            if(matchID == match.id) return false
        }
        bracketMatchIDs.add(match.id)
        return true
    }

    fun addManager(managerID: String, managerName: String, detail: String): Boolean {
        for (user in managers) {
            if (user.id == managerID) return false
        }
        managers.add(User(managerID, managerName, detail))
        return true
    }

    private fun generateGroups() {
        for(groupNumber in 1..NUMBER_OF_GROUPS) {
            val newGroup = Group(groupNumber)
            for(i in 0 until Group.GROUP_SIZE) {
                val indexInList = ((groupNumber - 1) * Group.GROUP_SIZE) + i
                newGroup.addTeam(teamIDs[indexInList])
            }
            groups.add(newGroup)
        }
    }

    //generated functions
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Tournament
        if (id != other.id) return false
        return true
    }
    override fun hashCode(): Int {
        return id.hashCode()
    }
}