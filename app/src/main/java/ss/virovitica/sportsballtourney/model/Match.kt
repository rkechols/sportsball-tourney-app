package ss.virovitica.sportsballtourney.model

import java.util.*

class Match(val teamA: Team, val teamB: Team) {
    val matchID: String = UUID.randomUUID().toString()
}