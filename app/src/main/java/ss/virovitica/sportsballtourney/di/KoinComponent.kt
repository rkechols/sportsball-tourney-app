package ss.virovitica.sportsballtourney.di

import com.firebase.ui.auth.AuthUI
import org.koin.core.module.Module
import org.koin.dsl.module
import ss.virovitica.sportsballtourney.activity.login.presenter.ILoginPresenter
import ss.virovitica.sportsballtourney.activity.login.presenter.LoginPresenter
import ss.virovitica.sportsballtourney.activity.login.view.ILoginView
import ss.virovitica.sportsballtourney.activity.main.presenter.IMainPresenter
import ss.virovitica.sportsballtourney.activity.main.presenter.MainPresenter
import ss.virovitica.sportsballtourney.activity.main.view.IMainView
import ss.virovitica.sportsballtourney.activity.tournaments.presenter.ITournamentsPresenter
import ss.virovitica.sportsballtourney.activity.tournaments.presenter.TournamentsPresenter
import ss.virovitica.sportsballtourney.activity.tournaments.view.ITournamentsView

//activities

val authModule = module {
    single { AuthUI.getInstance() }
}

val activityModule = module {
    factory<ILoginPresenter> { (view: ILoginView) -> LoginPresenter(view, get()) }
    factory<ITournamentsPresenter> { (view: ITournamentsView) -> TournamentsPresenter(view) }
    factory<IMainPresenter> { (view: IMainView) -> MainPresenter(view) }
    //TODO: add other activities' things
}

//component
val appComponent: List<Module> = listOf(activityModule, authModule)
