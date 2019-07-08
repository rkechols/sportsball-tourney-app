package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.ValueEventListener
import ss.virovitica.sportsballtourney.database.FirebaseDao.Companion.TOURNAMENT_TABLE
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.tournamentinfo.view.ITournamentInfoView
import ss.virovitica.sportsballtourney.model.Tournament

class TournamentInfoPresenter(private val view: ITournamentInfoView, private val auth: FirebaseAuth, private val database: ILiveDatabase):
    ITournamentInfoPresenter, ILiveDatabase.Listener {

    //members
    private var tournament: Tournament? = null
    private lateinit var databaseListener: ValueEventListener
    private var listening = false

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
        database.deleteTournament(tournament?.id ?: "")
    }

    override fun unsubscribe() {
        if(listening) database.removeListener(databaseListener, TOURNAMENT_TABLE)
        listening = false
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament, listener: ValueEventListener) {
        this.tournament = tournament
        databaseListener = listener
        listening = true
        getVisibility()
        view.fillViews(tournament)
    }
}