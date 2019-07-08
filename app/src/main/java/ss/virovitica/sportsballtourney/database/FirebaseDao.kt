package ss.virovitica.sportsballtourney.database

import android.util.Log
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*

class FirebaseDao: ILiveDatabase {
    companion object {
        private val database = FirebaseDatabase.getInstance()
        const val TOURNAMENT_TABLE = "tournaments"
    }
    //members
    private var deleting = false

    //functions

    override fun addTournament(tournament: Tournament) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.child(tournament.id).setValue(tournament)
    }

    override fun getAllTournaments(listener: ILiveDatabase.Listener) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
            }
            override fun onDataChange(data: DataSnapshot) {
                val newTournaments = LinkedList<Tournament>()
                data.children.forEach {
                    val tournament = it.getValue(Tournament::class.java)
                    if(tournament != null) newTournaments.add(tournament)
                }
                listener.tournamentsAllUpdate(newTournaments, this)
            }
        })
    }

    override fun getTournament(listener: ILiveDatabase.Listener, tournamentID: String) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
                listener.dataError(R.string.database_error)
            }
            override fun onDataChange(data: DataSnapshot) {
                if(deleting) return
                var success = false
                data.children.forEach {
                    val tournament = it.getValue(Tournament::class.java)
                    if(tournament != null && tournament.id == tournamentID) {
                        listener.tournamentUpdate(tournament, this)
                        success = true
                    }
                }
                if(!success) listener.dataError(R.string.tournament_not_found)
            }
        })
    }

    override fun deleteTournament(tournamentID: String) {
        deleting = true
        val table = database.getReference(TOURNAMENT_TABLE)
        table.child(tournamentID).removeValue()
    }

    override fun removeListener(listener: ValueEventListener, tableName: String) {
        val table = database.getReference(tableName)
        table.removeEventListener(listener)
    }
}