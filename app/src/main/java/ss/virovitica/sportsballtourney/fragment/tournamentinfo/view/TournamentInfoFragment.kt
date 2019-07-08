package ss.virovitica.sportsballtourney.fragment.tournamentinfo.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.fragment_tournament_info.*
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter.ITournamentInfoPresenter

class TournamentInfoFragment: Fragment(), ITournamentInfoView {
    companion object {
        const val KEY_TOURNAMENT_ID = "ss.virovitica.sportsballtourney.fragment.tournamentinfo.view.TournamentInfoFragment.KEY_TOURNAMENT_ID"
    }

    //members
    private val presenter: ITournamentInfoPresenter by inject { parametersOf(this) }

    //functions

    //***Fragment***//

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_tournament_info, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val tournamentID = arguments?.getString(KEY_TOURNAMENT_ID) ?: ""
        if(tournamentID != "") presenter.fetchTournament(tournamentID)
    }

    //***ITournamentInfoView***//

    override fun setGuestVisibility() {
        editUsersButton.visibility = GONE
        requestAccessButton.visibility = GONE
        editTeamsButton.visibility = GONE
        startTournamentButton.visibility = GONE
        deleteTournamentButton.visibility = GONE
    }

    override fun setOwnerVisibility() {
        editUsersButton.visibility = VISIBLE
        requestAccessButton.visibility = GONE
        editTeamsButton.visibility = VISIBLE
        startTournamentButton.visibility = VISIBLE
        deleteTournamentButton.visibility = VISIBLE
    }

    override fun setGeneralVisibility() {
        editUsersButton.visibility = GONE
        requestAccessButton.visibility = VISIBLE
        editTeamsButton.visibility = GONE
        startTournamentButton.visibility = GONE
        deleteTournamentButton.visibility = GONE
    }
}