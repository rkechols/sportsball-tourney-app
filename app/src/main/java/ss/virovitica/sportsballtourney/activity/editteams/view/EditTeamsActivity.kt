package ss.virovitica.sportsballtourney.activity.editteams.view

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.android.synthetic.main.activity_edit_teams.*
import kotlinx.android.synthetic.main.activity_tournaments.*
import org.jetbrains.anko.find
import org.jetbrains.anko.toast
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.activity.editteams.presenter.IEditTeamsPresenter
import ss.virovitica.sportsballtourney.adapter.EditTeamRecyclerAdapter
import ss.virovitica.sportsballtourney.dialog.NewTeamDialog
import ss.virovitica.sportsballtourney.dialog.NewTeamDialog.Companion.NEW_TEAM_DIALOG
import ss.virovitica.sportsballtourney.model.Team
import ss.virovitica.sportsballtourney.utility.`interface`.ToolbarManager

class EditTeamsActivity: AppCompatActivity(), IEditTeamsView, ToolbarManager, NewTeamDialog.Listener {
    companion object {
        const val KEY_TOURNAMENT_ID = "ss.virovitica.sportsballtourney.activity.editteams.view.EditTeamsActivity.KEY_TOURNAMENT_ID"
    }

    //members
    override val ctx: Context
        get() = this
    override val toolbar: Toolbar by lazy { find<Toolbar>(R.id.mainToolbar) }
    private val presenter: IEditTeamsPresenter by inject { parametersOf(this) }
    private val adapter = EditTeamRecyclerAdapter()

    //functions

    //***AppCompatActivity***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_teams)
        //set up the toolbar
        initToolbarEditTeams()
        enableHomeAsUp { onBackPressed() }
        //get info from the intent
        val tournamentID = intent.getStringExtra(KEY_TOURNAMENT_ID)
        presenter.fetchTournament(tournamentID)
        //set up the recycler
        teamRecycler.layoutManager = LinearLayoutManager(this)
        teamRecycler.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
        teamRecycler.adapter = adapter
    }

    override fun onDestroy() {
        presenter.unsubscribe()
        super.onDestroy()
    }

    //***IEditTeamsView***//

    override fun setTitle(title: String) {
        toolbarTitle = title
    }

    override fun setTeams(teams: List<Team>) {
        adapter.setTeams(teams)
    }

    //***ToolbarManager***//

    override fun newTeam() {
        if(!presenter.tournamentFull) NewTeamDialog(this).show(supportFragmentManager, NEW_TEAM_DIALOG)
        else toast(R.string.tournament_full)
    }

    //***NewTeamDialog.Listener***//

    override fun onSubmit(teamName: String) {
        val newTeam = Team(teamName)
        presenter.addTeam(newTeam)
    }
}