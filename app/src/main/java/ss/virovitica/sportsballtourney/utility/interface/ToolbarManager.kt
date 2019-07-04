package ss.virovitica.sportsballtourney.utility.`interface`

import android.util.Log
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable
import androidx.appcompat.widget.Toolbar
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.utility.ctx

interface ToolbarManager {
    //members
    val toolbar: Toolbar
    var toolbarTitle: String
        get() = toolbar.title.toString()
        set(value){
            toolbar.title = value
        }


    //functions

    private fun createUpDrawable() = DrawerArrowDrawable(toolbar.ctx).apply { progress = 1f }

    fun enableHomeAsUp(up: () -> Unit) {
        toolbar.navigationIcon = createUpDrawable()
        toolbar.setNavigationOnClickListener { up() }
    }

    /*fun initToolbarMain(){
        toolbar.inflateMenu(R.menu.menu_main)
        toolbar.setOnMenuItemClickListener{
            when(it.itemId){
                R.id.action_help -> openHelp()
                R.id.action_daily_radars -> toolbar.ctx.startActivity<RadarActivity>()
                else -> toolbar.ctx.toast(R.string.unknown_option)
            }
            true
        }
    }*/

    fun initToolbarTournaments(loggedIn: Boolean){
        if(loggedIn) { toolbar.inflateMenu(R.menu.menu_tournaments_toolbar) }
        else { toolbar.inflateMenu(R.menu.menu_tournaments_toolbar_guest) }
        toolbar.setOnMenuItemClickListener {
            when (it.itemId) {
                R.id.action_logout -> logout()
                R.id.action_new_tournament -> newTournament()
                else -> toolbar.ctx.toast(R.string.unknown_option)
            }
            true
        }
    }

    fun logout() {
        toolbar.ctx.toast(R.string.unknown_option)
        Log.e("ToolbarManager", "logout() function not implemented, but called")
    }

    fun newTournament() {
        toolbar.ctx.toast(R.string.unknown_option)
        Log.e("ToolbarManager", "newTournament() function not implemented, but called")
    }
}