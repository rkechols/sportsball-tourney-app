package ss.virovitica.sportsballtourney.fragment.matches.groups.presenter

import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.matches.groups.view.IGroupsView
import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*

class GroupsPresenter(private val view: IGroupsView, private val database: ILiveDatabase): IGroupsPresenter, ILiveDatabase.Listener {
    //members
    private val databaseListeners: MutableList<ValueEventListener> = LinkedList()
    override var teams: List<Team> = LinkedList()
        private set

    //functions

    //***IGroupsPresenter***//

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
        view.setTournament(tournament)
        database.getTeams(this, tournament.teamIDs)
        val allMatchIDs = LinkedList<String>()
        for(group in tournament.getGroups()) {
            allMatchIDs.addAll(group.getMatchIDs())
        }
        database.getMatches(this, allMatchIDs)
    }

    override fun teamsUpdate(teams: List<Team>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        val allPlayerIDs: MutableList<String> = LinkedList()
        for(team in teams) {
            allPlayerIDs.addAll(team.playerIDs)
        }
        database.getPlayers(this, allPlayerIDs)
        this.teams = teams
        view.setTeams(teams)
    }

    override fun matchesUpdate(matches: List<Match>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        view.setMatches(matches)
    }

    override fun dataError(messageID: Int) {
        view.ctx.toast(messageID)
    }
}