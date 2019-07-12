package ss.virovitica.sportsballtourney.dialog

import android.content.Context
import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialog
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.model.Match
import ss.virovitica.sportsballtourney.model.Team

class MatchBottomSheetDialog(context: Context, private val match: Match, teams: List<Team>): BottomSheetDialog(context) {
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

    //***BottomSheetDialog***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.view_match_detail)
        val preview = findViewById<RelativeLayout>(R.id.sheetHeader)
        findViewById<TextView>(R.id.scoreTeamA)?.text = match.scoreTeamA.toString()
        findViewById<TextView>(R.id.scoreTeamB)?.text = match.scoreTeamB.toString()
        findViewById<TextView>(R.id.nameTeamA)?.text = teamA?.name
        findViewById<TextView>(R.id.nameTeamB)?.text = teamB?.name
    }
}