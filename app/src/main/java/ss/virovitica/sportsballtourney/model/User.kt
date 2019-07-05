package ss.virovitica.sportsballtourney.model

data class User(val userID: String, val name: String) {
    constructor(): this(ANONYMOUS, ANONYMOUS)
    companion object {
        const val ANONYMOUS = "Anonymous"
    }
}