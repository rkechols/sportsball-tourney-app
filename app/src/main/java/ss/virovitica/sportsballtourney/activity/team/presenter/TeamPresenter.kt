package ss.virovitica.sportsballtourney.activity.team.presenter

import com.google.firebase.database.ValueEventListener
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.activity.team.view.ITeamView
import ss.virovitica.sportsballtourney.database.ILiveDatabase
import ss.virovitica.sportsballtourney.model.Player
import ss.virovitica.sportsballtourney.model.Team
import java.util.*

class TeamPresenter(private val view: ITeamView, private val database: ILiveDatabase): ITeamPresenter, ILiveDatabase.Listener {
    //members
    private val databaseListeners: MutableList<ValueEventListener> = LinkedList()

    //functions

    //***ITeamPresenter***//

    override fun fetchTeam(teamID: String) {
        database.getTeam(this, teamID)
    }

    override fun unsubscribe() {
        for(listener in databaseListeners) {
            database.removeListener(listener)
        }
        databaseListeners.clear()
    }

    //***ILiveDatabase.Listener***//

    override fun teamUpdate(team: Team, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        database.getPlayers(this, team.playerIDs)
        view.setTitle(team.name)
    }

    override fun playersUpdate(players: List<Player>, listener: ValueEventListener) {
        if(!databaseListeners.contains(listener)) databaseListeners.add(listener)
        view.setPlayers(players)
    }

    override fun dataError(messageID: Int) {
        view.ctx.toast(messageID)
    }
}