package ss.virovitica.sportsballtourney.database

import android.util.Log
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.model.Player
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.model.Tournament
import ss.virovitica.sportsballtourney.model.User
import java.util.*

class FirebaseDao: ILiveDatabase {
    companion object {
        private val database = FirebaseDatabase.getInstance()
        const val USER_TABLE = "users"
        const val TOURNAMENT_TABLE = "tournaments"
        const val TEAM_TABLE = "teams"
        const val PLAYER_TABLE = "players"
    }

    //functions

    override fun saveUser(user: User) {
        val table = database.getReference(USER_TABLE)
        table.child(user.id).setValue(user)
    }

    override fun getAllUsers(listener: ILiveDatabase.Listener) {
        val table = database.getReference(USER_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
            }
            override fun onDataChange(data: DataSnapshot) {
                val newUsers = LinkedList<User>()
                data.children.forEach {
                    val user = it.getValue(User::class.java)
                    if(user != null) newUsers.add(user)
                }
                listener.usersAllUpdate(newUsers, this)
            }
        })
    }

    override fun getUser(userID: String, listener: ILiveDatabase.Listener) {
        val table = database.getReference(USER_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
                listener.dataError(R.string.database_error)
            }
            override fun onDataChange(data: DataSnapshot) {
                var success = false
                data.children.forEach {
                    val user = it.getValue(User::class.java)
                    if(user != null && user.id == userID) {
                        listener.userUpdate(user, this)
                        success = true
                    }
                }
                if(!success) listener.dataError(R.string.user_not_found)
            }
        })
    }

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
        val table = database.getReference(TOURNAMENT_TABLE)
        table.child(tournamentID).removeValue()
    }

    override fun updateTournament(tournament: Tournament) {
        val table = database.getReference(TOURNAMENT_TABLE)
        table.child(tournament.id).setValue(tournament)
    }

    override fun addTeam(team: Team) {
        val table = database.getReference(TEAM_TABLE)
        table.child(team.id).setValue(team)
    }

    override fun getTeams(listener: ILiveDatabase.Listener, teamIDs: List<String>) {
        val table = database.getReference(TEAM_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
                listener.dataError(R.string.database_error)
            }
            override fun onDataChange(data: DataSnapshot) {
                val teams = LinkedList<Team>()
                var teamMissing = false
                for(teamID in teamIDs) {
                    var success = false
                    for(it in data.children) {
                        val team = it.getValue(Team::class.java)
                        if (team != null && team.id == teamID) {
                            teams.add(team)
                            success = true
                            break
                        }
                    }
                    if(!success) {
                        teamMissing = true
                    }
                }
                if(teamMissing) listener.dataError(R.string.team_not_found)
                listener.teamsUpdate(teams, this)
            }
        })
    }

    override fun getTeam(listener: ILiveDatabase.Listener, teamID: String) {
        val table = database.getReference(TEAM_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
                listener.dataError(R.string.database_error)
            }
            override fun onDataChange(data: DataSnapshot) {
                var success = false
                data.children.forEach {
                    val team = it.getValue(Team::class.java)
                    if(team != null && team.id == teamID) {
                        listener.teamUpdate(team, this)
                        success = true
                    }
                }
                if(!success) listener.dataError(R.string.team_not_found)
            }
        })
    }

    override fun updateTeam(team: Team) {
        val table = database.getReference(TEAM_TABLE)
        table.child(team.id).setValue(team)
    }

    override fun addPlayer(player: Player) {
        val table = database.getReference(PLAYER_TABLE)
        table.child(player.id).setValue(player)
    }

    override fun getPlayers(listener: ILiveDatabase.Listener, playerIDs: List<String>) {
        val table = database.getReference(PLAYER_TABLE)
        table.addValueEventListener(object: ValueEventListener {
            override fun onCancelled(e: DatabaseError) {
                Log.e("FirebaseDao", "Database read failed: " + e.message)
                listener.dataError(R.string.database_error)
            }
            override fun onDataChange(data: DataSnapshot) {
                val players = LinkedList<Player>()
                var playerMissing = false
                for(playerID in playerIDs) {
                    var success = false
                    for(it in data.children) {
                        val player = it.getValue(Player::class.java)
                        if (player != null && player.id == playerID) {
                            players.add(player)
                            success = true
                            break
                        }
                    }
                    if(!success) {
                        playerMissing = true
                    }
                }
                if(playerMissing) listener.dataError(R.string.player_not_found)
                listener.playersUpdate(players, this)
            }
        })
    }

    override fun deletePlayer(playerID: String) {
        val table = database.getReference(PLAYER_TABLE)
        table.child(playerID).removeValue()
    }

    override fun updatePlayer(player: Player) {
        val table = database.getReference(PLAYER_TABLE)
        table.child(player.id).setValue(player)
    }

    override fun removeListener(listener: ValueEventListener) {
        database.getReference(USER_TABLE).removeEventListener(listener)
        database.getReference(TOURNAMENT_TABLE).removeEventListener(listener)
        database.getReference(TEAM_TABLE).removeEventListener(listener)
        database.getReference(PLAYER_TABLE).removeEventListener(listener)
    }
}