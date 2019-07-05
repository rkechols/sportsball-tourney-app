package ss.virovitica.sportsballtourney.activity.main.presenter

import androidx.annotation.StringRes
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.main.view.IMainView
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.model.Tournament

class MainPresenter(private val view: IMainView, private val database: ILiveDatabase): IMainPresenter, ILiveDatabase.Listener {
    //members
    private var tournament: Tournament? = null

    //functions

    //***IMainPresenter***//

    override fun setTournament(tournamentID: String?) {
        if(tournamentID != null) database.getTournament(this, tournamentID)
        else dataError(R.string.no_tournament)
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentUpdate(tournament: Tournament) {
        this.tournament = tournament
        view.setTournament(tournament)
    }

    override fun dataError(@StringRes messageID: Int) {
        view.ctx.toast(messageID)
    }
}