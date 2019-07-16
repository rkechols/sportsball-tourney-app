package ss.virovitica.sportsballtourney.fragment.teams.presenter

import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.teams.view.ITeamsView
import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

class TeamsPresenter(private val view: ITeamsView, private val database: ILiveDatabase): ITeamsPresenter, ILiveDatabase.Listener {
    companion object {
        private const val TIE_POINTS = 1
        private const val WIN_POINTS = 3
    }
    //members
    private lateinit var tournament: Tournament
    private var teams: List<Team> = ArrayList()
    private val matches:  MutableMap<String, Match> = HashMap()
    private val groupStandings: MutableMap<Int, List<String>> = HashMap()
    private val databaseListeners: MutableList<ValueEventListener> = LinkedList()

    //functions

    //***ITeamsPresenter***//

    override fun fetchTournament(tournamentID: String) {
        database.getTournament(this, tournamentID)
    }

    override fun unsubscribe() {
        for(listener in databaseListeners) {
            database.removeListener(listener)
        }
        databaseListeners.clear()
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        this.tournament = tournament
        database.getTeams(this, tournament.teamIDs)
        val allMatchIDs = LinkedList<String>()
        for(group in tournament.getGroups()) {
            allMatchIDs.addAll(group.getMatchIDs())
        }
        database.getMatches(this, allMatchIDs)
        view.setGroups(tournament.getGroups())
    }

    override fun teamsUpdate(teams: List<Team>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        this.teams = teams
        view.setTeams(teams)
    }

    override fun matchesUpdate(matches: List<Match>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        this.matches.clear()
        for(match in matches) this.matches[match.id] = match
        generateGroupStandings()
        view.setStandings(groupStandings)
    }

    override fun dataError(messageID: Int) {
        view.ctx.toast(messageID)
    }

    //private

    private fun generateGroupStandings() {
        groupStandings.clear()
        for(group in tournament.getGroups()) {
            //initialize places to store point totals for each team
            val metaPointsMap = HashMap<String, Int>()
            val totalPointsMap = HashMap<String, Int>()
            for(teamID in group.getTeamIDs()) {
                metaPointsMap[teamID] = 0
                totalPointsMap[teamID] = 0
            }
            //count points
            for(matchID in group.getMatchIDs()) {
                val match = matches[matchID]
                if(match != null && match.finished) { //ready to be counted
                    val scoreA = match.scoreTeamA
                    val scoreB = match.scoreTeamB
                    //count meta-points
                    if(scoreA == scoreB) {
                        val oldPointsA = metaPointsMap[match.teamIdA]
                        if(oldPointsA != null) metaPointsMap[match.teamIdA] = oldPointsA + TIE_POINTS
                        val oldPointsB = metaPointsMap[match.teamIdB]
                        if(oldPointsB != null) metaPointsMap[match.teamIdB] = oldPointsB + TIE_POINTS
                    }
                    else if(scoreA > scoreB) {
                        val oldPointsA = metaPointsMap[match.teamIdA]
                        if(oldPointsA != null) metaPointsMap[match.teamIdA] = oldPointsA + WIN_POINTS
                    }
                    else { //scoreA < scoreB
                        val oldPointsB = metaPointsMap[match.teamIdB]
                        if(oldPointsB != null) metaPointsMap[match.teamIdB] = oldPointsB + WIN_POINTS
                    }
                    //count literal points
                    val oldTotalA = totalPointsMap[match.teamIdA]
                    if(oldTotalA != null) totalPointsMap[match.teamIdA] = oldTotalA + scoreA
                    val oldTotalB = totalPointsMap[match.teamIdB]
                    if(oldTotalB != null) totalPointsMap[match.teamIdB] = oldTotalB + scoreB
                }
            }
            //sort the group's teams according to standing
            val standingsList = ArrayList<String>(metaPointsMap.size)
            while(metaPointsMap.isNotEmpty()) {
                val highestMetaScore = metaPointsMap.values.max()
                val subList = LinkedList<String>()
                //copy the map for iteration purposes
                val metaPointsMapCopy = HashMap<String, Int>()
                metaPointsMapCopy.putAll(metaPointsMap)
                for(pair in metaPointsMapCopy) {
                    if(pair.value == highestMetaScore) {
                        //move the teamID from the map of scores to the sub-list
                        subList.add(pair.key)
                        metaPointsMap.remove(pair.key)
                    }
                }
                //check for ties in meta-points
                if(subList.size <= 1) standingsList.addAll(subList) //no tie
                else { //yes tie
                    //extract the total point sums for the teams that are tied by meta-points
                    val totalPointsMiniMap: MutableMap<String, Int> = HashMap()
                    for(id in subList) totalPointsMiniMap[id] = totalPointsMap[id] ?: 0
                    //sort out the teams based on total point sums
                    while(totalPointsMiniMap.isNotEmpty()) {
                        val highestScore = totalPointsMiniMap.values.max()
                        //copy the map for iteration purposes
                        val totalPointsMiniMapCopy = HashMap<String, Int>()
                        totalPointsMiniMapCopy.putAll(totalPointsMiniMap)
                        for(pair in totalPointsMiniMapCopy) {
                            //if teams are still tied, their order in the map is taken as an arbitrary tie-breaker
                            if(pair.value == highestScore) {
                                //move the teamID from the map of scores to the standings list
                                standingsList.add(pair.key)
                                totalPointsMiniMap.remove(pair.key)
                            }
                        }
                    }
                }
            }
            //save the final result
            groupStandings[group.groupNumber] = standingsList
        }
    }
}