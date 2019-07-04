package ss.virovitica.sportsballtourney.activity.login.view

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import kotlinx.android.synthetic.main.activity_login.*
import org.jetbrains.anko.find
import org.jetbrains.anko.toast
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.login.presenter.ILoginPresenter
import ss.virovitica.sportsballtourney.dialog.LoginDialog
import ss.virovitica.sportsballtourney.dialog.LoginDialog.Companion.LOGIN_DIALOG
import ss.virovitica.sportsballtourney.dialog.RegisterDialog
import ss.virovitica.sportsballtourney.dialog.RegisterDialog.Companion.REGISTER_DIALOG
import ss.virovitica.sportsballtourney.utility.`interface`.ToolbarManager

class LoginActivity: AppCompatActivity(), ILoginView, ToolbarManager, LoginDialog.Listener, RegisterDialog.Listener {
    //members
    override val ctx: Context
        get() = this
    override val toolbar: Toolbar by lazy { find<Toolbar>(R.id.toolbar) }
    private val presenter: ILoginPresenter by inject { parametersOf(this) }

    //functions

    //***AppCompatActivity***//

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.AppTheme)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        //set up the toolbar
        toolbarTitle = getString(R.string.app_name)
        //set up the buttons
        loginButton.setOnClickListener { loginDialog() }
        registerButton.setOnClickListener { registerDialog() }
        guestButton.setOnClickListener { toast("GUEST") } //TODO
    }

    //***LoginDialog.Listener***//

    override fun onLogin(username: String, password: String) {
        presenter.attemptLogin(username, password)
    }

    //***RegisterDialog.Listener***//

    override fun onRegister(username: String, password: String) {
        presenter.attemptRegister(username, password)
    }

    //private

    private fun loginDialog() {
        LoginDialog(this).show(supportFragmentManager, LOGIN_DIALOG)
    }

    private fun registerDialog() {
        RegisterDialog(this).show(supportFragmentManager, REGISTER_DIALOG)
    }
}