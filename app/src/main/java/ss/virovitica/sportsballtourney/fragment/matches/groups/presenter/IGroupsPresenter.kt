package ss.virovitica.sportsballtourney.fragment.matches.groups.presenter

interface IGroupsPresenter {
    fun fetchTournament(tournamentID: String)
    fun unsubscribe()
}