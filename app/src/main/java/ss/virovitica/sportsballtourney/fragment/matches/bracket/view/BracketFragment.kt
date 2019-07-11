package ss.virovitica.sportsballtourney.fragment.matches.bracket.view

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import kotlinx.android.synthetic.main.fragment_test.*
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.fragment.matches.bracket.presenter.IBracketPresenter

class BracketFragment: Fragment(), IBracketView {
    //members
    override val ctx: Context
        get() = context!!
    private val presenter: IBracketPresenter by inject{ parametersOf(this) }

    //functions

    //***Fragment***//

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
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