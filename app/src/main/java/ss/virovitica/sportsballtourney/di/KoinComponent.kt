package ss.virovitica.sportsballtourney.di

import org.koin.core.module.Module
import org.koin.dsl.module
import ss.virovitica.sportsballtourney.activity.login.presenter.ILoginPresenter
import ss.virovitica.sportsballtourney.activity.login.presenter.LoginPresenter
import ss.virovitica.sportsballtourney.activity.login.view.ILoginView
import ss.virovitica.sportsballtourney.activity.main.presenter.IMainPresenter
import ss.virovitica.sportsballtourney.activity.main.presenter.MainPresenter
import ss.virovitica.sportsballtourney.activity.main.view.IMainView

//activities

val activityModule = module {
    factory<ILoginPresenter> { (view: ILoginView) -> LoginPresenter(view) }
    factory<IMainPresenter> { (view: IMainView) -> MainPresenter(view) }
    //TODO: add other activities' things
}

//component
val appComponent: List<Module> = listOf(activityModule)
