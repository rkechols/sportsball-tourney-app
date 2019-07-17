package ss.virovitica.sportsballtourney.fragment.matches.bracket.view

import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.utility.`interface`.IView

interface IBracketView: IView {
    fun setMatches(matches: List<Match>)
}