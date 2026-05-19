package ru.mirea.gushchinnm.favoritebook

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.favoritebook.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val getActivityResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val userBook = data?.getStringExtra("USER_BOOK")
            val userQuote = data?.getStringExtra("USER_QUOTE")

            binding.textViewResult.text = "Название Вашей любимой книги: $userBook. Цитата: $userQuote"
        }
    }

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

        binding.btnOpenInput.setOnClickListener {
            val intent = Intent(this, ShareActivity::class.java)

            intent.putExtra("DEV_BOOK", "Пикник на обочине")
            intent.putExtra("DEV_QUOTE", "Счастье для всех даром, и пусть никто не уйдет обиженный!")

            // 3. Запускаем через лаунчер
            getActivityResult.launch(intent)
        }
    }
}