package ss.virovitica.sportsballtourney.activity.main.presenter

import androidx.annotation.StringRes
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.main.view.IMainView
import ss.virovitica.sportsballtourney.database.FirebaseDao.Companion.TOURNAMENT_TABLE
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.model.Tournament
import ss.virovitica.sportsballtourney.model.User
import ss.virovitica.sportsballtourney.utility.detail
import ss.virovitica.sportsballtourney.utility.safeDisplayName

class MainPresenter(private val view: IMainView, private val database: ILiveDatabase, private val auth: FirebaseAuth):
    IMainPresenter, ILiveDatabase.Listener {

    //members
    private var tournament: Tournament? = null
    private lateinit var databaseListener: ValueEventListener
    private var listening = false

    //functions

    //***IMainPresenter***//

    override fun setTournament(tournamentID: String?) {
        if(tournamentID != null) database.getTournament(this, tournamentID)
        else dataError(R.string.no_tournament)
    }

    override fun getUserDetails() {
        val user = auth.currentUser
        if(user == null) view.setUserDetails(User())
        else view.setUserDetails(User(user.uid, user.safeDisplayName, user.detail))
    }

    override fun getTournament() = tournament

    override fun unsubscribe() {
        if(listening) database.removeListener(databaseListener, TOURNAMENT_TABLE)
        listening = false
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament, listener: ValueEventListener) {
        this.tournament = tournament
        databaseListener = listener
        listening = true
        view.setToolbarTitle(tournament.name)
    }

    override fun dataError(@StringRes messageID: Int) {
        view.ctx.toast(messageID)
    }
}