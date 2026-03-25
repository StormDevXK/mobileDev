package ru.mirea.gushchinnm.multiactivity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val TAG = "Lifecycle_Main"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.i(TAG, "onCreate()")
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.buttonSend).setOnClickListener {
            onClickNewActivity()
        }

    }

    private fun onClickNewActivity() {
        val editTextName = findViewById<EditText>(R.id.editText)
        val inputText = editTextName.text.toString()
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra("key", "MIREA - $inputText")
        startActivity(intent)
    }


    override fun onStart() { super.onStart(); Log.i(TAG, "onStart()") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume()") }
    override fun onPause() { super.onPause(); Log.i(TAG, "onPause()") }
    override fun onStop() { super.onStop(); Log.i(TAG, "onStop()") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy()") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart()") }
}