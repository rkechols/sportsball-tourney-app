package ss.virovitica.sportsballtourney.utility

import com.kizitonwose.time.minutes
import com.kizitonwose.time.seconds
import org.junit.Assert
import org.junit.Test

class FunctionsTest {
    @Test
    fun secondsToMinuteSecondsStringTest() {
        var interval = 29.seconds + 3.minutes
        var output = secondsToMinuteSecondsString(interval)
        println(output)
        Assert.assertEquals("3:29", output)

        interval = 9.seconds + 31.minutes
        output = secondsToMinuteSecondsString(interval)
        println(output)
        Assert.assertEquals("31:09", output)

        interval = 66.seconds + 20.minutes
        output = secondsToMinuteSecondsString(interval)
        println(output)
        Assert.assertEquals("21:06", output)

        interval = 76.seconds + 120.minutes
        output = secondsToMinuteSecondsString(interval)
        println(output)
        Assert.assertEquals("121:16", output)
    }
}