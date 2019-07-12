package ss.virovitica.sportsballtourney.utility

import androidx.annotation.IdRes
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.kizitonwose.time.Interval
import com.kizitonwose.time.Second
import com.kizitonwose.time.minutes
import java.lang.StringBuilder
import kotlin.math.round
import kotlin.math.truncate

fun switchToFragment(fm: FragmentManager, @IdRes fragmentDestinationID: Int, newFragment: Fragment) {
    val currentFragment = fm.findFragmentById(fragmentDestinationID)
    if(currentFragment != null) fm.beginTransaction().remove(currentFragment).commit()
    fm.beginTransaction().add(fragmentDestinationID, newFragment).commit()
}

fun secondsToMinuteSecondsString(duration: Interval<Second>): String {
    val minutesCount = truncate(duration.inMinutes.value).toInt()
    val secondsInterval = duration - minutesCount.minutes
    val secondsCount = round(secondsInterval.value).toInt()
    val builder = StringBuilder()
    builder.append(minutesCount)
    builder.append(':')
    builder.append(secondsCount.toString().padStart(2, '0'))
    return builder.toString()
}