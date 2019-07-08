package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

import com.google.firebase.auth.FirebaseAuth
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.fragment.tournamentinfo.view.ITournamentInfoView
import ss.virovitica.sportsballtourney.model.Tournament

class TournamentInfoPresenter(private val view: ITournamentInfoView, private val auth: FirebaseAuth, private val database: ILiveDatabase):
    ITournamentInfoPresenter, ILiveDatabase.Listener {

    //members
    private var tournament: Tournament? = null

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

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament) {
        this.tournament = tournament
        getVisibility()
    }
}