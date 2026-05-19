package ru.mirea.gushchinnm.thread

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.thread.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.calculateButton.setOnClickListener {
            val classText = binding.classCountEditText.text.toString()
            val daysText = binding.daysCountEditText.text.toString()
            if (classText.isEmpty() || daysText.isEmpty()) {
                binding.resultText.text = "Пожалуйста, введите все данные!"
                return@setOnClickListener
            }
            val classNum = classText.toFloat()
            val daysNum = daysText.toFloat()
            Thread {
                val currentThread = Thread.currentThread()
                val oldName = currentThread.name
                currentThread.name = "МОЙ НОМЕР ГРУППЫ: 50, НОМЕР ПО СПИСКУ: 14, МОЙ ЛЮБИМЫЙ ФИЛЬМ: Проект \"Аве мария\""
                val newName = currentThread.name
                Log.d("ThreadProject", "Имя потока до: $oldName")
                Log.d("ThreadProject", "Имя потока после: $newName")

                val averageClassesPerDay = if (daysNum > 0) {
                    classNum / daysNum
                } else {
                    0f
                }

                val resultString = """
                    Старое имя потока: $oldName
                    Новое имя потока: $newName
                    
                    В среднем пар в день: ${averageClassesPerDay}
                """.trimIndent()
                runOnUiThread {
                    binding.resultText.text = resultString
                }
            }.start()
        }
    }
}