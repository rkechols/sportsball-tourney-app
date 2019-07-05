package ss.virovitica.sportsballtourney.activity.tournaments.presenter

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.tournaments.view.ITournamentsView
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.model.Tournament
import ss.virovitica.sportsballtourney.utility.detail
import ss.virovitica.sportsballtourney.utility.safeDisplayName

class TournamentsPresenter(private val view: ITournamentsView, private val database: ILiveDatabase, private val auth: FirebaseAuth):
    ITournamentsPresenter, ILiveDatabase.Listener {
    //members
    override val loggedIn
        get() = (auth.currentUser != null)

    //functions

    //***ITournamentsPresenter***//

    override fun fetchTournaments() {
        database.getAllTournaments(this)
    }

    override fun makeTournament(tourneyName: String) {
        val user = auth.currentUser
        if(user == null) {
            Log.e("TournamentsPresenter", "Unauthorized tournament creation")
            view.ctx.toast(R.string.please_login)
            return
        }
        val newTournament = Tournament(tourneyName)
        newTournament.addManager(user.uid, user.safeDisplayName, user.detail)
        database.addTournament(newTournament)
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentsAllUpdate(tournaments: List<Tournament>) {
        view.setTournaments(tournaments)
    }
}