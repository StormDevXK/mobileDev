package ru.mirea.gushchinnm.intentapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.mirea.gushchinnm.intentapp.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSendTime.setOnClickListener {

            val dateInMillis = System.currentTimeMillis()
            val format = "yyyy-MM-dd HH:mm:ss"
            val sdf = SimpleDateFormat(format, Locale.getDefault())
            val dateString = sdf.format(Date(dateInMillis))

            val intent = Intent(this, SecondActivity::class.java)

            intent.putExtra("TIME_KEY", dateString)

            startActivity(intent)
        }
    }
}