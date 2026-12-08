package com.daklok.biblelockscreen

import android.content.Context
import com.google.gson.Gson
import java.util.Calendar
import java.util.Date

data class QuranAyah(
    val surahNumber: Int,
    val surahName: String,
    val ayahNumber: Int,
    val arabicText: String,
    val translation: String
)

data class QuranTranslationSource(
    val title: String,
    val publisher: String,
    val sourceName: String,
    val sourceUrl: String,
    val translationId: String,
    val version: String,
    val lastUpdated: String,
    val transcript: String
)

data class QuranDataset(
    val schemaVersion: Int,
    val status: String,
    val translation: QuranTranslationSource,
    val ayahs: List<QuranAyah>
)

/**
 * Loads the bundled Quran dataset and selects one stable ayah for the
 * current local calendar day. The current asset is intentionally a
 * one-ayah prototype seed, not the complete Quran.
 */
object QuranProvider {
    private const val ASSET_NAME = "quran_id_sample.json"

    fun loadDataset(context: Context): QuranDataset? {
        return try {
            context.assets.open(ASSET_NAME).bufferedReader(Charsets.UTF_8).use { reader ->
                Gson().fromJson(reader, QuranDataset::class.java)
            }
        } catch (exception: Exception) {
            exception.printStackTrace()
            null
        }
    }

    fun getDailyAyah(context: Context, date: Date = Date()): QuranAyah? {
        val ayahs = loadDataset(context)?.ayahs.orEmpty()
        if (ayahs.isEmpty()) return null

        val calendar = Calendar.getInstance().apply { time = date }
        val dayIndex = calendar.get(Calendar.YEAR).toLong() * 366L +
            calendar.get(Calendar.DAY_OF_YEAR).toLong()
        val index = Math.floorMod(dayIndex, ayahs.size.toLong()).toInt()

        return ayahs[index]
    }

    fun getTranslationSource(context: Context): QuranTranslationSource? =
        loadDataset(context)?.translation
}
