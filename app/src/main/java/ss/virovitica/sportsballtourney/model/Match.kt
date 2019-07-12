package ss.virovitica.sportsballtourney.model

import com.kizitonwose.time.Interval
import com.kizitonwose.time.Second
import java.util.*

data class Match(val teamIdA: String, val teamIdB: String) {
    constructor(): this("TEAM ID ERROR", "TEAM ID ERROR")

    //members
    val id: String = UUID.randomUUID().toString()
    private val goalsTeamA: MutableList<Goal> = LinkedList()
    private val goalsTeamB: MutableList<Goal> = LinkedList()
    val scoreTeamA: Int
        get() = goalsTeamA.size
    val scoreTeamB: Int
        get() = goalsTeamB.size
    var finished = false
        private set

    //functions

    fun pointTeamA(time: Interval<Second>, scoringPlayerID: String = "") {
        goalsTeamA.add(Goal(time, scoringPlayerID))
    }

    fun pointTeamB(time: Interval<Second>, scoringPlayerID: String = "") {
        goalsTeamB.add(Goal(time, scoringPlayerID))
    }

    fun finish() {
        finished = true
    }

    fun getGoalsTeamA(): List<Goal> = goalsTeamA
    fun getGoalsTeamB(): List<Goal> = goalsTeamB

    //generated functions
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Match
        if (id != other.id) return false
        return true
    }
    override fun hashCode(): Int {
        return id.hashCode()
    }
}