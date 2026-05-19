package ru.mirea.gushchinnm.cryptoloader

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.cryptoloader.databinding.ActivityMainBinding
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec
import androidx.loader.app.LoaderManager
import androidx.loader.content.Loader

class MainActivity : AppCompatActivity(), LoaderManager.LoaderCallbacks<String> {
    private lateinit var binding: ActivityMainBinding
    private val loaderID = 1234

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
        binding.btnEncrypt.setOnClickListener {
            val phrase = binding.etPhrase.text.toString()

            if (phrase.isNotEmpty()) {
                // 1. Генерируем секретный ключ
                val secretKey = generateKey()

                // 2. Шифруем фразу введенную пользователем
                val encryptedBytes = encryptMsg(phrase, secretKey)

                // 3. Упаковываем зашифрованные данные и ключ в Bundle
                val bundle = Bundle()
                bundle.putByteArray(MyLoader.ARG_WORD, encryptedBytes)
                bundle.putByteArray("key", secretKey.encoded)

                // 4. Запускаем (или перезапускаем) Loader
                // Используем restartLoader вместо initLoader, чтобы кнопка работала много раз
                LoaderManager.getInstance(this).restartLoader(loaderID, bundle, this)

                Toast.makeText(this, "Отправлено на расшифровку в фоне...", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Введите фразу!", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onCreateLoader(id: Int, args: Bundle?): Loader<String> {
        if (id == loaderID) {
            Toast.makeText(this, "onCreateLoader: Запуск", Toast.LENGTH_SHORT).show()
            return MyLoader(this, args)
        }
        throw IllegalArgumentException("Неверный ID Loader'a")
    }

    // Вызывается, когда фоновая работа закончена и есть результат
    override fun onLoadFinished(loader: Loader<String>, data: String?) {
        if (loader.id == loaderID) {
            Log.d("CryptoLoader", "onLoadFinished: $data")
            // Выводим РАСШИФРОВАННЫЙ результат на экран!
            Toast.makeText(this, "Расшифровано: $data", Toast.LENGTH_LONG).show()
        }
    }

    // Вызывается при сбросе загрузчика (очистка ресурсов)
    override fun onLoaderReset(loader: Loader<String>) {
        Log.d("CryptoLoader", "onLoaderReset")
    }

    // --- Методы шифрования (из методички) ---

    private fun generateKey(): SecretKey {
        return try {
            val sr = SecureRandom.getInstance("SHA1PRNG")
            sr.setSeed("any data used as random seed".toByteArray())
            val kg = KeyGenerator.getInstance("AES")
            kg.init(256, sr)
            SecretKeySpec(kg.generateKey().encoded, "AES")
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }

    private fun encryptMsg(message: String, secret: SecretKey): ByteArray {
        return try {
            val cipher = Cipher.getInstance("AES")
            cipher.init(Cipher.ENCRYPT_MODE, secret)
            cipher.doFinal(message.toByteArray())
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }
}