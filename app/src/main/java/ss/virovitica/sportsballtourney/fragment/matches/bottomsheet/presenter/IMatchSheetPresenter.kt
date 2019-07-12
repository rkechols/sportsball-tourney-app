package ss.virovitica.sportsballtourney.fragment.matches.bottomsheet.presenter

interface IMatchSheetPresenter {
    fun fetchMatch(matchID: String)
    fun unsubscribe()
    fun finishMatch()
}