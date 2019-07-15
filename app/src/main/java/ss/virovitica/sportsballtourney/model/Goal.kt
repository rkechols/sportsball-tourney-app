package ss.virovitica.sportsballtourney.model

data class Goal(val time: Int, val scoringPlayerID: String) {
    constructor(): this(0, "PLAYER ID ERROR")
}