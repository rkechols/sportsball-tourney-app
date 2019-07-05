package ss.virovitica.sportsballtourney.model

data class User(val userID: String = ANONYMOUS, val name: String = ANONYMOUS, val detail: String = "") {
    companion object {
        const val ANONYMOUS = "Anonymous"
    }
}