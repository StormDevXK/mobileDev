package ru.mirea.gushchinnm.multiactivity

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import ru.mirea.gushchinnm.multiactivity.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private val TAG = "Lifecycle_Second"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "onCreate()")

        val textViewResult = findViewById<TextView>(R.id.textView)

        // Получаем переданные данные
        val receivedText = intent.getStringExtra("key")

        // Устанавливаем текст, если он не null
        if (receivedText != null) {
            textViewResult.text = receivedText
        }
    }

    override fun onStart() { super.onStart(); Log.i(TAG, "onStart()") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume()") }
    override fun onPause() { super.onPause(); Log.i(TAG, "onPause()") }
    override fun onStop() { super.onStop(); Log.i(TAG, "onStop()") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy()") }
}