package ss.virovitica.sportsballtourney.model

import java.util.*

class Player(val name: String) {
    constructor(name: String, number: Int?): this(name) {
        this.number = number
    }

    //members
    val playerID: String = UUID.randomUUID().toString()
    var number: Int? = null
        private set
}