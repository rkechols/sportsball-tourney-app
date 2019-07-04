package ss.virovitica.sportsballtourney.activity.login.presenter

import android.content.Intent
import com.firebase.ui.auth.AuthUI
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.login.view.ILoginView

class LoginPresenter(private val view: ILoginView, private val authUI: AuthUI): ILoginPresenter {
    override fun buildLoginIntent(): Intent {
        //choose authentication providers
        val providers = arrayListOf(
            /*AuthUI.IdpConfig.PhoneBuilder().build(),
            AuthUI.IdpConfig.GoogleBuilder().build(),*/
            AuthUI.IdpConfig.EmailBuilder().build())
        //create and launch sign-in intent
        return authUI.createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .setLogo(R.drawable.ic_launcher_foreground)
            .setTheme(R.style.AppTheme)
            .build()
    }
}