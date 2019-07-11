package ss.virovitica.sportsballtourney.fragment.matches.groups.view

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
import ss.virovitica.sportsballtourney.fragment.matches.groups.presenter.IGroupsPresenter

class GroupsFragment: Fragment(), IGroupsView {
    //members
    override val ctx: Context
        get() = context!!
    private val presenter: IGroupsPresenter by inject{ parametersOf(this) }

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
        testText.text = "GROUPS FRAGMENT"
    }

    override fun onDestroy() {
        presenter.unsubscribe()
        super.onDestroy()
    }
}