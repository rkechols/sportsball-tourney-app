package ss.virovitica.sportsballtourney.activity.tournaments.presenter

import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.activity.tournaments.view.ITournamentsView
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.model.Tournament

class TournamentsPresenter(private val view: ITournamentsView, private val database: ILiveDatabase): ITournamentsPresenter, ILiveDatabase.Listener {
    //members
    override var loggedIn = false

    //functions

    //***ITournamentsPresenter***//

    override fun fetchTournaments() {
        database.getTournaments(this)
    }

    override fun makeTournament(tourneyName: String) {
        view.ctx.toast("make tournament $tourneyName")
        database.addTournament(Tournament(tourneyName))
    }

    //***ILiveDatabase.Listener***//

    override fun tournamentsUpdate(tournaments: List<Tournament>) {
        view.setTournaments(tournaments)
    }
}