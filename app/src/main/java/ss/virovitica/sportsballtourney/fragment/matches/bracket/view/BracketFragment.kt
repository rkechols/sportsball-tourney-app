package ss.virovitica.sportsballtourney.fragment.matches.bracket.view

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.fragment_test.*
import org.jetbrains.anko.toast
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.fragment.matches.MatchesFragment
import ss.virovitica.sportsballtourney.fragment.matches.bracket.presenter.IBracketPresenter

class BracketFragment: Fragment(), IBracketView {
    companion object {
        const val KEY_TOURNAMENT_ID = "ss.virovitica.sportsballtourney.fragment.matches.bracket.view.BracketFragment.KEY_TOURNAMENT_ID"
    }

    //members
    override val ctx: Context
        get() = context!!
    private val presenter: IBracketPresenter by inject{ parametersOf(this) }

    //functions

    //***Fragment***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //get info from the arguments
        val tournamentID = arguments?.getString(KEY_TOURNAMENT_ID)
        ctx.toast(tournamentID ?: "NO ID")
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_test, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        testText.text = "BRACKET FRAGMENT"
    }

    override fun onDestroy() {
        presenter.unsubscribe()
        super.onDestroy()
    }
}