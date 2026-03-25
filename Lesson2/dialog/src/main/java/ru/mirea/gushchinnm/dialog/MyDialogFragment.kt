package ru.mirea.gushchinnm.dialog

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class MyDialogFragment : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireActivity())

        builder.setTitle("Здравствуй МИРЭА!")
            .setMessage("Успех близок?")
            .setIcon(R.mipmap.ic_launcher_round)

            .setPositiveButton("Иду дальше") { dialog, _ ->
                (requireActivity() as MainActivity).onOkClicked()
                dialog.cancel()
            }

            .setNeutralButton("На паузе") { dialog, _ ->
                (requireActivity() as MainActivity).onNeutralClicked()
                dialog.cancel()
            }

            .setNegativeButton("Нет") { dialog, _ ->
                (requireActivity() as MainActivity).onCancelClicked()
                dialog.cancel()
            }

        return builder.create()
    }
}