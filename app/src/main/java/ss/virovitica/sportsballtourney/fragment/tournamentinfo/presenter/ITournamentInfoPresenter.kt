package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

interface ITournamentInfoPresenter {
    fun fetchTournament(tournamentID: String)
    fun getVisibility()
    fun deleteTournament()
    fun fetchTeams(teamIDs: List<String>)
    fun unsubscribe()
}