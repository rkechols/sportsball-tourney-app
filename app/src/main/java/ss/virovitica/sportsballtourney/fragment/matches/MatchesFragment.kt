package ss.virovitica.sportsballtourney.fragment.matches

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.fragment_matches.*
import ss.virovitica.sportsballtourney.R
import android.graphics.PorterDuff
import android.os.Build
import android.widget.Button
import androidx.annotation.ColorRes
import ss.virovitica.sportsballtourney.fragment.matches.bracket.view.BracketFragment
import ss.virovitica.sportsballtourney.fragment.matches.groups.view.GroupsFragment
import ss.virovitica.sportsballtourney.utility.switchToFragment

class MatchesFragment: Fragment() {
    //members
    private var groupsShown = false
    private val groupsFragment = GroupsFragment()
    private val bracketFragment = BracketFragment()

    //functions

    private fun selectGroupsTab() {
        if(groupsShown) return
        groupsShown = true
        tintViewDrawable(groupsNavigation, R.color.colorPrimaryDark)
        tintViewDrawable(bracketNavigation, R.color.colorWhite)
        switchToFragment(activity!!.supportFragmentManager, R.id.innerFragmentHolder, groupsFragment)
    }

    private fun selectBracketTab() {
        if(!groupsShown) return
        groupsShown = false
        tintViewDrawable(groupsNavigation, R.color.colorWhite)
        tintViewDrawable(bracketNavigation, R.color.colorPrimaryDark)
        switchToFragment(activity!!.supportFragmentManager, R.id.innerFragmentHolder, bracketFragment)
    }

    private fun tintViewDrawable(view: Button, @ColorRes colorID: Int) {
        //get the appropriate color
        val tempActivity = activity
        val color = if(tempActivity != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            resources.getColor(colorID, tempActivity.theme)
        } else resources.getColor(colorID)
        //set the text and drawable to be that color
        view.setTextColor(color)
        for (drawable in view.compoundDrawables) {
            drawable?.setColorFilter(color, PorterDuff.Mode.SRC_ATOP)
        }
    }

    //***Fragment***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //TODO
        //get info from the intent
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_matches, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //set up the custom bottom navigation
        groupsNavigation.setOnClickListener { selectGroupsTab() }
        bracketNavigation.setOnClickListener { selectBracketTab() }
        selectGroupsTab() //select the first tab
    }
}