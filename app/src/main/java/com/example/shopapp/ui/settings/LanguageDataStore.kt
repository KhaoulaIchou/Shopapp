package com.example.shopapp.ui.settings

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("settings")

class LanguageDataStore(private val context: Context) {

    companion object {
        val LANG_KEY = stringPreferencesKey("language")
    }

    val languageFlow = context.dataStore.data.map {
        it[LANG_KEY] ?: "fr"
    }

    suspend fun saveLanguage(lang: String) {
        context.dataStore.edit {
            it[LANG_KEY] = lang
        }
    }
}
