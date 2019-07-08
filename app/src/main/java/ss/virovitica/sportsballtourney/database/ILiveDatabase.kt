package ss.virovitica.sportsballtourney.database

import android.util.Log
import androidx.annotation.StringRes
import com.google.firebase.database.ValueEventListener
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament

interface ILiveDatabase {
    fun addTournament(tournament: Tournament)
    fun getAllTournaments(listener: Listener)
    fun getTournament(listener: Listener, tournamentID: String)
    fun deleteTournament(tournamentID: String)
    fun getTeams(listener: Listener, teamIDs: List<String>)
    fun removeListener(listener: ValueEventListener, tableName: String)

    interface Listener {
        fun tournamentsAllUpdate(tournaments: List<Tournament>, listener: ValueEventListener) {
            Log.e("ILiveDatabase.Listener", "tournamentsAllUpdate() not implemented, but called")
        }
        fun tournamentUpdate(tournament: Tournament, listener: ValueEventListener) {
            Log.e("ILiveDatabase.Listener", "tournamentUpdate() not implemented, but called")
        }
        fun teamsUpdate(teams: List<Team>, listener: ValueEventListener) {
            Log.e("ILiveDatabase.Listener", "teamUpdate() not implemented, but called")
        }
        fun dataError(@StringRes messageID: Int) {
            Log.e("ILiveDatabase.Listener", "dataError() not implemented, but called")
        }
    }
}