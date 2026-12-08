package com.daklok.biblelockscreen

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Stores the user's voluntary reading confirmation for the current
 * device-local calendar date. No account or network access is required.
 */
object DailyReadingManager {
    private const val PREFS_NAME = "iqro_prefs"
    private const val KEY_COMPLETED_DATE = "daily_reading_completed_date"

    private fun localDateKey(date: Date = Date()): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(date)

    fun isCompleted(context: Context, date: Date = Date()): Boolean {
        val storedDate = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_COMPLETED_DATE, null)
        return storedDate == localDateKey(date)
    }

    fun markCompleted(context: Context, date: Date = Date()) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_COMPLETED_DATE, localDateKey(date))
            .apply()
    }
}
