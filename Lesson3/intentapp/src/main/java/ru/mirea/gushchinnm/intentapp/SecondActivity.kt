package ru.mirea.gushchinnm.intentapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.mirea.gushchinnm.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val timeString = intent.getStringExtra("TIME_KEY") ?: "Время неизвестно"

        val myStudentNumber = 14 * 14

        val finalText = "КВАДРАТ ЗНАЧЕНИЯ МОЕГО НОМЕРА ПО СПИСКУ В ГРУППЕ СОСТАВЛЯЕТ $myStudentNumber, а текущее время $timeString"

        binding.tvResult.text = finalText
    }
}