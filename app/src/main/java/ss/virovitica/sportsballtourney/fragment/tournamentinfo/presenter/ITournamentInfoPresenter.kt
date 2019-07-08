package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

import ss.virovitica.sportsballtourney.model.Tournament

interface ITournamentInfoPresenter {
    val tournament: Tournament
    fun fetchTournament(tournamentID: String)
    fun setVisibility()
    fun deleteTournament()
    fun fetchTeams(teamIDs: List<String>)
    fun unsubscribe()
    fun startTournament()
}