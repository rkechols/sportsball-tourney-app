package ss.virovitica.sportsballtourney.activity.main.view

import ss.virovitica.sportsballtourney.model.Tournament
import ss.virovitica.sportsballtourney.utility.`interface`.IView

interface IMainView: IView {
    fun setTournament(tournament: Tournament)
}