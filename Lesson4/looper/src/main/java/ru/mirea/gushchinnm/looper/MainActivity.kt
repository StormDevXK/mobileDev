package ru.mirea.gushchinnm.looper

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.mirea.gushchinnm.looper.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var myLooper: MyLooper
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
        val mainThreadHandler = object : Handler(Looper.getMainLooper()) {
            override fun handleMessage(msg: Message) {
                val result = msg.data.getString("result")
                Log.d(MainActivity::class.java.simpleName, "Ответ от фонового потока: $result")
                Toast.makeText(this@MainActivity, result, Toast.LENGTH_LONG).show()
            }
        }

        myLooper = MyLooper(mainThreadHandler)
        myLooper.start()

        binding.btnSend.setOnClickListener {
            val ageText = binding.etAge.text.toString()
            val profession = binding.etProfession.text.toString()

            if (ageText.isNotEmpty() && profession.isNotEmpty()) {
                val age = ageText.toInt()

                val msg = Message.obtain()
                val bundle = Bundle()
                bundle.putInt("AGE", age)
                bundle.putString("PROFESSION", profession)
                msg.data = bundle

                if (myLooper.mHandler != null) {
                    myLooper.mHandler!!.sendMessage(msg)
                    Log.d("MainActivity", "Сообщение отправлено в очередь!")
                } else {
                    Log.e("MainActivity", "Handler еще не инициализирован")
                }

            } else {
                Toast.makeText(this, "Заполните все поля!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
