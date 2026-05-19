package ru.mirea.gushchinnm.favoritebook

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.favoritebook.databinding.ActivityMainBinding
import ru.mirea.gushchinnm.favoritebook.databinding.ActivityShareBinding

class ShareActivity : AppCompatActivity() {
    private lateinit var binding: ActivityShareBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShareBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val devBook = intent.getStringExtra("DEV_BOOK")
        val devQuote = intent.getStringExtra("DEV_QUOTE")

        binding.tvDevBook.text = "Любимая книга разработчика: $devBook"
        binding.tvDevQuote.text = "Цитата из книги: $devQuote"

        binding.btnSendDataBack.setOnClickListener {
            val userBook = binding.etUserBook.text.toString()
            val userQuote = binding.etUserQuote.text.toString()

            val resultIntent = Intent()
            resultIntent.putExtra("USER_BOOK", userBook)
            resultIntent.putExtra("USER_QUOTE", userQuote)

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}