package ss.virovitica.sportsballtourney.fragment.tournamentinfo.view

import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament

interface ITournamentInfoView {
    fun setGuestVisibility()
    fun setOwnerVisibility()
    fun setGeneralVisibility()
    fun fillViews(tournament: Tournament)
    fun addTeams(teams: List<Team>)
}