package ss.virovitica.sportsballtourney.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import kotlinx.android.synthetic.main.dialog_new_player.*
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R

class NewPlayerDialog(private val listener: Listener): DialogFragment() {
    companion object {
        const val NEW_PLAYER_DIALOG = "ss.virovitica.sportsballtourney.dialog.NewPlayerDialog"
    }

    interface Listener {
        fun onSubmit(playerName: String, playerNumber: Int?)
    }

    //functions

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return activity?.let {
            val builder = AlertDialog.Builder(it)
            // Get the layout inflater
            val inflater = requireActivity().layoutInflater
            val dialogView = inflater.inflate(R.layout.dialog_new_player, null)
            builder.setView(dialogView)
                .setTitle(R.string.new_player)
                .setPositiveButton(R.string.ok) { _, _ -> } //see onStart for positive action
                .setNegativeButton(R.string.cancel) { dialog, _ -> dialog.cancel() }
                .create()
        } ?: throw IllegalStateException("Activity cannot be null")
    }

    override fun onStart() {
        super.onStart()
        (dialog as AlertDialog).getButton(Dialog.BUTTON_POSITIVE).setOnClickListener {
            //setting the button action like this removes the automatic call to dismiss()
            val playerName = dialog.playerNameInput.editableText.toString()
            val playerNumberString = dialog.playerNumberInput.editableText.toString()
            var playerNumber: Int?
            try {
                playerNumber = playerNumberString.toInt()
            }
            catch(e: NumberFormatException) {
                playerNumber = null
            }
            val thisContext = context
            if(playerName == "") thisContext?.toast(thisContext.getString(R.string.empty_field))
            else {
                listener.onSubmit(playerName, playerNumber)
                dialog.dismiss()
            }
        }
    }
}