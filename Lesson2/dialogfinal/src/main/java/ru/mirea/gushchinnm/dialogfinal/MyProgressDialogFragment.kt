package ru.mirea.gushchinnm.dialogfinal

import android.app.Dialog
import android.app.ProgressDialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

class MyProgressDialogFragment : DialogFragment() {

    @Suppress("DEPRECATION")
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val progressDialog = ProgressDialog(requireActivity())
        progressDialog.setTitle("Загрузка данных")
        progressDialog.setMessage("Пожалуйста, подождите...")
        progressDialog.isIndeterminate = true

        progressDialog.setButton(Dialog.BUTTON_NEGATIVE, "Отмена") { dialog, _ ->
            dialog.cancel()
        }

        return progressDialog
    }
}