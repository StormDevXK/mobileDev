package ru.mirea.gushchinnm.data_thread

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.data_thread.databinding.ActivityMainBinding
import java.util.concurrent.TimeUnit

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
        val explanationText = """
            Последовательность запуска: runn1 -> runn2 -> runn3
            
            Различия методов:
            1. runOnUiThread — метод Activity. Если вызван из главного потока, код выполняется немедленно. Если из фонового — ставится в очередь UI-потока.
            2. post — метод класса View. Просто ставит задачу в очередь главного потока для скорейшего выполнения.
            3. postDelayed — метод класса View. Ставит задачу в очередь UI-потока, но с указанной задержкой по времени.
        """.trimIndent()

        // Создаем три задачи (Runnable)
        val runn1 = Runnable { binding.tvInfo.text = "Выполнен: runn1\n" }
        val runn2 = Runnable { binding.tvInfo.append("Выполнен: runn2\n") }
        val runn3 = Runnable {
            binding.tvInfo.append("Выполнен: runn3\n\n")
            // Выводим теоретический ответ в конце
            binding.tvInfo.append(explanationText)
        }

        // Запускаем фоновый поток, как указано в методичке
        Thread {
            try {
                // 1. Ждем 2 секунды
                TimeUnit.SECONDS.sleep(2)
                // Отправляем runn1 (выполнится сразу после 2 сек)
                runOnUiThread(runn1)

                // 2. Ждем еще 1 секунду (итого прошло 3 секунды)
                TimeUnit.SECONDS.sleep(1)

                // 3. Отправляем runn3 с задержкой 2 секунды
                // Он встанет в очередь и выполнится только на 5-й секунде
                binding.tvInfo.postDelayed(runn3, 2000)

                // 4. Отправляем runn2 без задержки
                // Он выполнится сразу (на 3-й секунде), обогнав runn3!
                binding.tvInfo.post(runn2)

            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }.start()
    }
}