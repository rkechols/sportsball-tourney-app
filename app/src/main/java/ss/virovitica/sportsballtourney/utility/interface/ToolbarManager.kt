package ss.virovitica.sportsballtourney.utility.`interface`

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable
import androidx.appcompat.widget.Toolbar
import ss.virovitica.sportsballtourney.utility.ctx

interface ToolbarManager {
    val toolbar: Toolbar

    var toolbarTitle: String
        get() = toolbar.title.toString()
        set(value){
            toolbar.title = value
        }

    /*fun initToolbarMain(){
        toolbar.inflateMenu(R.menu.menu_main)
        toolbar.setOnMenuItemClickListener{
            when(it.itemId){
                R.id.action_help -> openHelp()
                R.id.action_daily_radars -> toolbar.ctx.startActivity<RadarActivity>()
                else -> toolbar.ctx.toast("Unknown option")
            }
            true
        }
    }*/

    /*fun initToolbarSmall(){
        toolbar.inflateMenu(R.menu.menu_small)
        toolbar.setOnMenuItemClickListener{
            when(it.itemId){
                R.id.action_help -> openHelp()
                else -> toolbar.ctx.toast("Unknown option")
            }
            true
        }
    }*/

    fun enableHomeAsUp(up: () -> Unit) {
        toolbar.navigationIcon = createUpDrawable()
        toolbar.setNavigationOnClickListener { up() }
    }

    private fun createUpDrawable() = DrawerArrowDrawable(toolbar.ctx).apply { progress = 1f }
}