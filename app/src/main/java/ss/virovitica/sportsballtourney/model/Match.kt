package ss.virovitica.sportsballtourney.model

import java.util.*

data class Match(val teamA: Team, val teamB: Team) {
    val id: String = UUID.randomUUID().toString()

    //generated functions
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Match
        if (teamA != other.teamA) return false
        if (teamB != other.teamB) return false
        if (id != other.id) return false
        return true
    }
    override fun hashCode(): Int {
        var result = teamA.hashCode()
        result = 31 * result + teamB.hashCode()
        result = 31 * result + id.hashCode()
        return result
    }
}