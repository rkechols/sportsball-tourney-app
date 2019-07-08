package ss.virovitica.sportsballtourney.activity.editteams.presenter

interface IEditTeamsPresenter {
    fun fetchTournament(tournamentID: String)
    fun fetchTeams(teamIDs: List<String>)
    fun unsubscribe()
}