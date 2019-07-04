package ss.virovitica.sportsballtourney.activity.tournaments.presenter

import ss.virovitica.sportsballtourney.activity.tournaments.view.ITournamentsView

class TournamentsPresenter(private val view: ITournamentsView): ITournamentsPresenter {
    override var loggedIn = false
}