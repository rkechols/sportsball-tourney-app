package ss.virovitica.sportsballtourney.model

import java.util.*

class Match(val teamA: Team, val teamB: Team) {
    val id: String = UUID.randomUUID().toString()
}