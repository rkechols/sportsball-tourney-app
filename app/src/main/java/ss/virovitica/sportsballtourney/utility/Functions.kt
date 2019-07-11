package ss.virovitica.sportsballtourney.utility

import androidx.annotation.IdRes
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

fun switchToFragment(fm: FragmentManager, @IdRes fragmentDestinationID: Int, newFragment: Fragment) {
    val currentFragment = fm.findFragmentById(fragmentDestinationID)
    if(currentFragment != null) fm.beginTransaction().remove(currentFragment).commit()
    fm.beginTransaction().add(fragmentDestinationID, newFragment).commit()
}

