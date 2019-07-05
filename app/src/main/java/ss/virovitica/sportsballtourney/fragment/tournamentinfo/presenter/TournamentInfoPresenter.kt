package ss.virovitica.sportsballtourney.fragment.tournamentinfo.presenter

import com.google.firebase.auth.FirebaseAuth
import ss.virovitica.sportsballtourney.fragment.tournamentinfo.view.ITournamentInfoView

class TournamentInfoPresenter(private val view: ITournamentInfoView, private val auth: FirebaseAuth): ITournamentInfoPresenter {
    override fun getVisibility() {
        val user = auth.currentUser
        if(user == null) {
            view.setGuestVisibility()
        } //TODO: add a case that asks if the user is in the list of managers for this tournament
        else {
            view.setGeneralVisibility()
        }
    }
}