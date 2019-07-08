package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.tournamentinfo.view.ITournamentInfoView
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*

class TournamentInfoPresenter(private val view: ITournamentInfoView, private val auth: FirebaseAuth, private val database: ILiveDatabase):
    ITournamentInfoPresenter, ILiveDatabase.Listener {

    //members
    private var tournament: Tournament? = null
    private val databaseListeners: MutableList<ValueEventListener> = LinkedList()
    private var isDeleting = false

    //functions

    //***ITournamentInfoPresenter***//

    override fun fetchTournament(tournamentID: String) { database.getTournament(this, tournamentID) }

    override fun getVisibility() {
        val user = auth.currentUser
        if(user == null) { //guest
            view.setGuestVisibility()
        }
        else { //logged in
            var isManager = false
            val tournamentSnapshot = tournament ?: Tournament()
            for (manager in tournamentSnapshot.managers) {
                //scan the tournament's list of managing users for the current user
                if(manager.userID == user.uid) {
                    isManager = true
                    break
                }
            }
            if(isManager) { //manager
                view.setOwnerVisibility()
            }
            else { //non-manager, but logged in
                view.setGeneralVisibility()
            }
        }
    }

    override fun deleteTournament() {
        isDeleting = true
        database.deleteTournament(tournament?.id ?: "")
    }

    override fun fetchTeams(teamIDs: List<String>) {
        database.getTeams(this, teamIDs)
    }

    override fun unsubscribe() {
        for(listener in databaseListeners) {
            database.removeListener(listener)
        }
        databaseListeners.clear()
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament, listener: ValueEventListener) {
        this.tournament = tournament
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        getVisibility()
        view.fillViews(tournament)
    }

    override fun teamsUpdate(teams: List<Team>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        view.addTeams(teams)
    }

    override fun dataError(messageID: Int) {
        if(isDeleting) {
            isDeleting = false
            return
        }
        Log.i("TournamentInfoPresenter", "dataError called")
    }
}