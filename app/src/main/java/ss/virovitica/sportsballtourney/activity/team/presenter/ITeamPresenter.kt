package ss.virovitica.sportsballtourney.activity.team.presenter

interface ITeamPresenter {
    fun fetchTeam(teamID: String)
    fun unsubscribe()
}