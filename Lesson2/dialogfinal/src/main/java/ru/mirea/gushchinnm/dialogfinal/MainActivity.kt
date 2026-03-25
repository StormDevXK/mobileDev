package ru.mirea.gushchinnm.dialogfinal

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttonTime = findViewById<Button>(R.id.buttonTime)
        val buttonDate = findViewById<Button>(R.id.buttonDate)
        val buttonProgress = findViewById<Button>(R.id.buttonProgress)
        val buttonSnackbar = findViewById<Button>(R.id.buttonSnackbar)

        buttonTime.setOnClickListener {
            val timeDialog = MyTimeDialogFragment()
            timeDialog.show(supportFragmentManager, "timePicker")
        }

        buttonDate.setOnClickListener {
            val dateDialog = MyDateDialogFragment()
            dateDialog.show(supportFragmentManager, "datePicker")
        }

        buttonProgress.setOnClickListener {
            val progressDialog = MyProgressDialogFragment()
            progressDialog.show(supportFragmentManager, "progress")
        }

        buttonSnackbar.setOnClickListener { view ->
            Snackbar.make(view, "Это Snackbar!", Snackbar.LENGTH_LONG)
                .setAction("Понятно") {
                    Toast.makeText(this, "Кнопка нажата", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }

    fun onTimeSet(hour: Int, minute: Int) {
        val timeStr = String.format("Вы выбрали время: %02d:%02d", hour, minute)
        Toast.makeText(this, timeStr, Toast.LENGTH_LONG).show()
    }

    fun onDateSet(year: Int, month: Int, day: Int) {
        val dateStr = "Вы выбрали дату: $day/$month/$year"
        Toast.makeText(this, dateStr, Toast.LENGTH_LONG).show()
    }
}