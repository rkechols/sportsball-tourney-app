package ss.virovitica.sportsballtourney.activity.login.presenter

interface ILoginPresenter {
    fun attemptLogin(username: String, password: String)
    fun attemptRegister(username: String, password: String)
}