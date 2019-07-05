package ss.virovitica.sportsballtourney.database

import android.util.Log
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import ss.virovitica.sportsballtourney.model.Tournament
import java.util.*

class FirebaseDao: ILiveDatabase {
    companion object {
        private val database = FirebaseDatabase.getInstance()
        private const val TOURNAMENT_TABLE = "tournaments"
    }

    //functions

    override fun addTournament(tournament: Tournament) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.push().setValue(tournament)
    }

    override fun getTournaments(listener: ILiveDatabase.Listener) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
            }
            override fun onDataChange(data: DataSnapshot) {
                val newTournaments = LinkedList<Tournament>()
                data.children.forEach {
                    val tournament = it.getValue(Tournament::class.java)
                    println("wait")
                    //newTournaments.add(it.value as Tournament)
                }
                listener.tournamentsUpdate(newTournaments)
            }
        })
    }
}