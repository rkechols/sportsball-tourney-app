package ss.virovitica.sportsballtourney.activity.main.presenter

import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.activity.main.view.IMainView

class MainPresenter(private val view: IMainView): IMainPresenter {
    override fun setTournament(tournamentID: String?) {
        //TODO: retrieve tournament from firebase and send its data to the view
        view.ctx.toast("fetch tournament from internet")
    }
}