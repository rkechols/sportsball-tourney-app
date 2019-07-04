package ss.virovitica.sportsballtourney.database

import ss.virovitica.sportsballtourney.model.Tournament

interface ILiveDatabase {
    fun addTournament(tournament: Tournament)
    fun getTournaments(listener: Listener)

    interface Listener {
        fun tournamentsUpdate(tournaments: List<Tournament>)
    }
}