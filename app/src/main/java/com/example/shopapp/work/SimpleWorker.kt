package com.example.shopapp.work

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import android.util.Log

class SimpleWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {

    override fun doWork(): Result {
        Log.d("WORKER", "Simple Worker executed!")
        return Result.success()
    }
}
