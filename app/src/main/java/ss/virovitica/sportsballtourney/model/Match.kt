package ss.virovitica.sportsballtourney.model

import java.util.*

data class Match(val teamIdA: String, val teamIdB: String) {
    val id: String = UUID.randomUUID().toString()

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