package ss.virovitica.sportsballtourney.fragment.bottomsheet.presenter

interface IMatchSheetPresenter {
    fun fetchMatch(matchID: String)
    fun unsubscribe()
    fun finishMatch()
}