package ss.virovitica.sportsballtourney.dialog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.android.synthetic.main.view_goal.view.*
import kotlinx.android.synthetic.main.view_match_detail.*
import kotlinx.android.synthetic.main.view_match_preview.nameTeamA
import kotlinx.android.synthetic.main.view_match_preview.nameTeamB
import kotlinx.android.synthetic.main.view_match_preview.scoreTeamA
import kotlinx.android.synthetic.main.view_match_preview.scoreTeamB
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.utility.secondsToMinuteSecondsString

class MatchBottomSheet(private val match: Match, teams: List<Team>): BottomSheetDialogFragment() {
    companion object {
        const val MATCH_BOTTOM_SHEET = "ss.virovitica.sportsballtourney.dialog.MatchBottomSheet"
    }
    //members
    private var teamA: Team? = null
    private var teamB: Team? = null

    //constructor
    init {
        for(team in teams) {
            if(team.id == match.teamIdA) teamA = team
            if(team.id == match.teamIdB) teamB = team
        }
    }

    //***BottomSheetDialogFragment***//

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.view_match_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //set up
        scoreTeamA.text = match.scoreTeamA.toString()
        scoreTeamB.text = match.scoreTeamB.toString()
        nameTeamA.text = teamA?.name
        nameTeamB.text = teamB?.name
        //fill in info about points
        for(goal in match.getGoalsTeamA()) {
            val goalView = layoutInflater.inflate(R.layout.view_goal, null, false)
            goalView.goalPlayerText.text = goal.scoringPlayerID //TODO
            goalView.goalTimeText.text = secondsToMinuteSecondsString(goal.time)
            pointsTeamA.addView(goalView)
        }
        for(goal in match.getGoalsTeamB()) {
            val goalView = layoutInflater.inflate(R.layout.view_goal, null, false)
            goalView.goalPlayerText.text = goal.scoringPlayerID //TODO
            goalView.goalTimeText.text = secondsToMinuteSecondsString(goal.time)
            pointsTeamB.addView(goalView)
        }
    }
}