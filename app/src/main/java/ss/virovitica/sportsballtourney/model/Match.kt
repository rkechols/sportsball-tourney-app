package ss.virovitica.sportsballtourney.model

import java.util.*

data class Match(val teamA: Team, val teamB: Team) {
    val id: String = UUID.randomUUID().toString()
}