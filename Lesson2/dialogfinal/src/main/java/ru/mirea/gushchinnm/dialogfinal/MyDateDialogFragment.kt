package ru.mirea.gushchinnm.dialogfinal

import android.app.DatePickerDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.DatePicker
import androidx.fragment.app.DialogFragment
import java.util.Calendar

class MyDateDialogFragment : DialogFragment(), DatePickerDialog.OnDateSetListener {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        // Получаем текущую дату
        val c = Calendar.getInstance()
        val year = c.get(Calendar.YEAR)
        val month = c.get(Calendar.MONTH)
        val day = c.get(Calendar.DAY_OF_MONTH)

        // Возвращаем экземпляр DatePickerDialog
        return DatePickerDialog(requireActivity(), this, year, month, day)
    }

    override fun onDateSet(view: DatePicker?, year: Int, month: Int, dayOfMonth: Int) {
        // Вызываем метод из MainActivity, передавая дату
        // Обратите внимание: month начинается с 0 (январь = 0), поэтому прибавляем 1
        (requireActivity() as MainActivity).onDateSet(year, month + 1, dayOfMonth)
    }
}