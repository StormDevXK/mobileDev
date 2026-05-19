package ru.mirea.gushchinnm.serviceapp

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.IBinder
import androidx.core.app.NotificationCompat

class PlayerService : Service() {

    private lateinit var mediaPlayer: MediaPlayer
    private val CHANNEL_ID = "ForegroundServiceChannel"

    override fun onBind(intent: Intent): IBinder? {
        // Мы используем Started Service, поэтому onBind не нужен
        return null
    }

    override fun onCreate() {
        super.onCreate()

        // 1. Создаем канал уведомлений
        val notificationManager = getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Гущин НМ Notification",
            NotificationManager.IMPORTANCE_LOW
        )
        channel.description = "MIREA Channel"
        notificationManager.createNotificationChannel(channel)

        // 2. Создаем само уведомление
        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Музыкальный плеер")
            .setContentText("Играет: Игнатий Винтуров - Тело-убийца")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setPriority(NotificationCompat.PRIORITY_LOW)

        // 3. Запускаем Foreground Service
        startForeground(1, builder.build())

        // 4. Инициализируем плеер файлом из res/raw/music.mp3
        mediaPlayer = MediaPlayer.create(this, R.raw.music)
        mediaPlayer.isLooping = false
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Начинаем воспроизведение
        mediaPlayer.start()

        // Слушатель окончания трека
        mediaPlayer.setOnCompletionListener {
            // Если трек закончился, убираем уведомление и останавливаем сервис
            stopForeground(STOP_FOREGROUND_REMOVE)
            stopSelf()
        }

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        // Принудительная остановка
        if (mediaPlayer.isPlaying) {
            mediaPlayer.stop()
        }
        mediaPlayer.release()
        stopForeground(STOP_FOREGROUND_REMOVE)
    }
}