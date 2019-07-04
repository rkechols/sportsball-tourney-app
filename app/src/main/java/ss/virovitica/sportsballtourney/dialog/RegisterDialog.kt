package ss.virovitica.sportsballtourney.dialog

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import kotlinx.android.synthetic.main.dialog_register.*
import kotlinx.android.synthetic.main.dialog_register.view.*
import org.jetbrains.anko.toast
import ss.virovitica.sportsballtourney.R

class RegisterDialog(private val listener: Listener): DialogFragment() {
    companion object {
        const val REGISTER_DIALOG = "ss.virovitica.sportsballtourney.dialog.RegisterDialog"
    }

    interface Listener {
        fun onRegister(username: String, password: String)
    }

    //functions

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return activity?.let {
            val builder = AlertDialog.Builder(it)
            // Get the layout inflater
            val inflater = requireActivity().layoutInflater
            val dialogView = inflater.inflate(R.layout.dialog_register, null)
            builder.setView(dialogView)
                .setTitle(R.string.new_user)
                .setPositiveButton(R.string.ok) { _, _ -> } //see onStart for the positive action
                .setNegativeButton(R.string.cancel) { dialog, _ -> dialog.cancel() }
                .create()
        } ?: throw IllegalStateException("Activity cannot be null")
    }

    override fun onStart() {
        super.onStart()
        (dialog as AlertDialog).getButton(Dialog.BUTTON_POSITIVE).setOnClickListener {
            //setting the button action like this removes the automatic call to dismiss()
            val username = dialog.usernameInput.editableText.toString()
            val password = dialog.passwordInput.editableText.toString()
            val passwordCopy = dialog.passwordConfirmationInput.editableText.toString()
            val thisContext = context
            if(username == "" || password == "") thisContext?.toast(thisContext.getString(R.string.empty_field))
            else if(password != passwordCopy) thisContext?.toast(thisContext.getString(R.string.password_mismatch))
            else {
                listener.onRegister(username, password)
                dialog.dismiss()
            }
        }
    }
}