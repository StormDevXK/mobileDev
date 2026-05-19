package ru.mirea.gushchinnm.cryptoloader

import android.content.Context
import android.os.Bundle
import android.os.SystemClock
import androidx.loader.content.AsyncTaskLoader
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec

class MyLoader(
    context: Context,
    private val args: Bundle?
) : AsyncTaskLoader<String>(context) {

    companion object {
        const val ARG_WORD = "word"
    }

    override fun onStartLoading() {
        super.onStartLoading()
        // Обязательный вызов для запуска загрузчика
        forceLoad()
    }

    // Этот метод работает В ФОНОВОМ ПОТОКЕ
    override fun loadInBackground(): String? {
        // Эмулируем долгую работу (как в методичке)
        SystemClock.sleep(2000)

        if (args != null) {
            // 1. Достаем зашифрованные байты и ключ из Bundle
            val cryptText = args.getByteArray(ARG_WORD)
            val keyBytes = args.getByteArray("key")

            if (cryptText != null && keyBytes != null) {
                // 2. Восстанавливаем оригинальный ключ
                val originalKey: SecretKey = SecretKeySpec(keyBytes, 0, keyBytes.size, "AES")

                // 3. Дешифруем текст и возвращаем его
                return decryptMsg(cryptText, originalKey)
            }
        }
        return null
    }

    // Метод дешифровки (из методички)
    private fun decryptMsg(cipherText: ByteArray, secret: SecretKey): String {
        return try {
            val cipher = Cipher.getInstance("AES")
            cipher.init(Cipher.DECRYPT_MODE, secret)
            String(cipher.doFinal(cipherText))
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }
}