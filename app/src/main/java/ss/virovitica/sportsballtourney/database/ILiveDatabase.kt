package ss.virovitica.sportsballtourney.database

import android.util.Log
import androidx.annotation.StringRes
import ss.virovitica.sportsballtourney.model.Tournament

interface ILiveDatabase {
    fun addTournament(tournament: Tournament)
    fun getAllTournaments(listener: Listener)
    fun getTournament(listener: Listener, tournamentID: String)

    interface Listener {
        fun tournamentsAllUpdate(tournaments: List<Tournament>) {
            Log.e("ILiveDatabase.Listener", "tournamentsAllUpdate() not implemented, but called")
        }
        fun tournamentUpdate(tournament: Tournament) {
            Log.e("ILiveDatabase.Listener", "tournamentUpdate() not implemented, but called")
        }
        fun dataError(@StringRes messageID: Int) {
            Log.e("ILiveDatabase.Listener", "dataError() not implemented, but called")
        }
    }
}