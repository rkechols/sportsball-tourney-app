package ss.virovitica.sportsballtourney.fragment.matches.bracket.presenter

import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.matches.bracket.view.IBracketView
import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*

class BracketPresenter(private val view: IBracketView, private val database: ILiveDatabase): IBracketPresenter, ILiveDatabase.Listener {
    //members
    private val databaseListeners: MutableList<ValueEventListener> = LinkedList()

    //functions

    //***IBracketPresenter***//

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
        database.getTeams(this, tournament.teamIDs)
        database.getMatches(this, tournament.getBracketMatchIDs())
    }

    override fun teamsUpdate(teams: List<Team>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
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