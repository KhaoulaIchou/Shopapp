package com.example.shopapp.work

import android.content.Context
import android.util.Log
import androidx.work.*

class ConstraintsWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {

    override fun doWork(): Result {
        Log.d("WORKER", "Constraints Worker executed!")
        return Result.success()
    }
}
