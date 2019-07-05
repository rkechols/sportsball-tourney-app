package ss.virovitica.sportsballtourney.activity.tournaments.view

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.firebase.ui.auth.AuthUI
import kotlinx.android.synthetic.main.activity_tournaments.*
import org.jetbrains.anko.*
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.login.view.LoginActivity
import ss.virovitica.sportsballtourney.activity.tournaments.presenter.ITournamentsPresenter
import ss.virovitica.sportsballtourney.adapter.TournamentRecyclerAdapter
import ss.virovitica.sportsballtourney.dialog.LogoutDialog
import ss.virovitica.sportsballtourney.dialog.LogoutDialog.Companion.LOGOUT_DIALOG
import ss.virovitica.sportsballtourney.dialog.NewTournamentDialog
import ss.virovitica.sportsballtourney.dialog.NewTournamentDialog.Companion.NEW_TOURNAMENT_DIALOG
import ss.virovitica.sportsballtourney.model.Tournament
import ss.virovitica.sportsballtourney.utility.`interface`.ToolbarManager

class TournamentsActivity: AppCompatActivity(), ITournamentsView, LogoutDialog.Listener, NewTournamentDialog.Listener, ToolbarManager {
    companion object {
        const val KEY_LOGGED_IN = "ss.virovitica.sportsballtourney.activity.tournaments.view.TournamentsActivity.KEY_LOGGED_IN"
    }

    //members
    override val ctx: Context
        get() = this
    override val toolbar: Toolbar by lazy { find<Toolbar>(R.id.toolbar) }
    private val presenter: ITournamentsPresenter by inject { parametersOf(this) }
    private val authUI: AuthUI by inject()
    private val adapter = TournamentRecyclerAdapter()

    //functions

    //***AppCompatActivity***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tournaments)
        //get stuff from the intent
        presenter.loggedIn = intent.getBooleanExtra(KEY_LOGGED_IN, false)
        //set up the toolbar
        initToolbarTournaments(presenter.loggedIn)
        toolbarTitle = getString(R.string.all_tournaments)
        //set up the RecyclerView
        tournamentRecycler.layoutManager = LinearLayoutManager(this)
        tournamentRecycler.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        tournamentRecycler.adapter = adapter
        //pull tournaments from the database
        presenter.fetchTournaments()
    }

    override fun onBackPressed() { attemptLogout() }

    //***ITournamentsView***//

    override fun setTournaments(tournaments: List<Tournament>) { adapter.setTournaments(tournaments) }

    //***LogoutDialog.Listener***//

    override fun onLogout() { executeLogout() }

    //***NewTournamentDialog.Listener***//

    override fun onSubmit(tourneyName: String) {
        presenter.makeTournament(tourneyName)
    }

    //***ToolbarManager***//

    override fun logout() { attemptLogout() }

    override fun newTournament() {
        NewTournamentDialog(this).show(supportFragmentManager, NEW_TOURNAMENT_DIALOG)
    }

    //private

    private fun attemptLogout() {
        LogoutDialog(this).show(supportFragmentManager, LOGOUT_DIALOG)
    }

    private fun executeLogout() {
        authUI.signOut(this).addOnCompleteListener {
            startActivity(intentFor<LoginActivity>().clearTop())
            toast(R.string.logged_out)
        }
    }
}