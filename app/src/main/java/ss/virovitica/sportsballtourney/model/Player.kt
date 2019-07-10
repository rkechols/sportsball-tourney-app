package ss.virovitica.sportsballtourney.model

import java.util.*

data class Player(var name: String) {
    constructor(name: String, number: Int?): this(name) {
        this.number = number
    }
    constructor(): this("PLAYER NAME ERROR")

    //members
    val id: String = UUID.randomUUID().toString()
    var number: Int? = null
    val numberText: String
        get() =
            if(number == null) ""
            else number.toString()

    //generated functions
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false
        other as Player
        if (name != other.name) return false
        if (id != other.id) return false
        if (number != other.number) return false
        return true
    }
    override fun hashCode(): Int {
        var result = name.hashCode()
        result = 31 * result + id.hashCode()
        result = 31 * result + (number ?: 0)
        return result
    }
}