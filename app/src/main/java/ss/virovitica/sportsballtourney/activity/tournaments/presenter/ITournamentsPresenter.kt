package ss.virovitica.sportsballtourney.activity.tournaments.presenter

interface ITournamentsPresenter {
    val loggedIn: Boolean
    fun fetchTournaments()
    fun makeTournament(tourneyName: String)
    fun unsubscribe()
}