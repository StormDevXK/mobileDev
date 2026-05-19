package ru.mirea.gushchinnm.looper

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.util.Log

class MyLooper(private val mainHandler: Handler) : Thread() {
    var mHandler: Handler? = null

    override fun run() {
        Log.d("MyLooper", "Запуск фонового потока (run)")
        Looper.prepare()

        mHandler = object : Handler(Looper.myLooper()!!) {
            override fun handleMessage(msg: Message) {
                val age = msg.data.getInt("AGE")
                val profession = msg.data.getString("PROFESSION") ?: "Неизвестно"

                Log.d("MyLooper", "Получено задание: Возраст=$age, Профессия=$profession")
                Log.d("MyLooper", "Уходим в сон на $age секунд...")

                try {
                    Thread.sleep(age * 1000L)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }

                val resultMessage = Message()
                val bundle = Bundle()
                bundle.putString("result", "Готово! Ваша профессия: $profession. Задержка составила $age сек.")
                resultMessage.data = bundle
                mainHandler.sendMessage(resultMessage)
            }
        }
        Looper.loop()
    }
}