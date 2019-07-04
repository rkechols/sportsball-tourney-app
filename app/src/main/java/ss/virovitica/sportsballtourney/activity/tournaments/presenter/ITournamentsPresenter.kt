package ss.virovitica.sportsballtourney.activity.tournaments.presenter

interface ITournamentsPresenter {
    var loggedIn: Boolean
    fun fetchTournaments()
    fun makeTournament(tourneyName: String)
}