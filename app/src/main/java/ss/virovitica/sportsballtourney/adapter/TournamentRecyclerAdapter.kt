package ss.virovitica.sportsballtourney.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.view_tournament.view.*
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R
import ss.virovitica.sportsballtourney.model.Tournament

class TournamentRecyclerAdapter: RecyclerView.Adapter<TournamentRecyclerAdapter.TournamentHolder>() {
    //members
    private var tournaments: List<Tournament> = ArrayList()

    //functions

    fun setTournaments(tournaments: List<Tournament>) {
        this.tournaments = tournaments
        notifyDataSetChanged()
    }

    override fun getItemCount() = tournaments.size
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        TournamentHolder(LayoutInflater.from(parent.context).inflate(R.layout.view_tournament, parent, false))
    override fun onBindViewHolder(holder: TournamentHolder, position: Int) { holder.bind(tournaments[position]) }

    //child class of ViewHolder
    class TournamentHolder(parent: View) : RecyclerView.ViewHolder(parent), View.OnClickListener {
        init { parent.setOnClickListener(this) }

        //members
        private lateinit var context: Context

        //functions
        internal fun bind(tournament: Tournament) {
            context = itemView.context
            //set fields
            itemView.tournamentNameText.text = tournament.name
            itemView.inProgressText.text =
                if(!tournament.started) context.getString(R.string.not_started)
                else {
                    if(!tournament.finished) context.getString(R.string.in_progress)
                    else context.getString(R.string.finished)
                }
        }
        override fun onClick(view: View) {
            //TODO: open main activity with the given tournament
            context.toast("CLICK")
        }
    }
}