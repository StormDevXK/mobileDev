package ru.mirea.gushchinnm.workmanager

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

class UploadWorker(
    context: Context,
    params: WorkerParameters
    ) : Worker(context, params) {

    private val TAG = "UploadWorker"

    override fun doWork(): Result {
        Log.d(TAG, "doWork: Задача началась!")
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(applicationContext, "WorkManager: Задача началась!", Toast.LENGTH_SHORT).show()
        }

        try {
            TimeUnit.SECONDS.sleep(10)
        } catch (e: InterruptedException) {
            e.printStackTrace()
            return Result.failure()
        }
        Log.d(TAG, "doWork: Задача успешно завершена!")
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(applicationContext, "WorkManager: Задача успешно завершена!", Toast.LENGTH_LONG).show()
        }

        return Result.success()
    }
}