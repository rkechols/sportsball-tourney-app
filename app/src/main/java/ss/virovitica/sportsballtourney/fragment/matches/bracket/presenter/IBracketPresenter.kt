package ss.virovitica.sportsballtourney.fragment.matches.bracket.presenter

interface IBracketPresenter {
    fun fetchTournament(tournamentID: String)
    fun unsubscribe()
}