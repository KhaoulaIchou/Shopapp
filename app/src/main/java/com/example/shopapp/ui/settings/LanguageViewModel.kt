package com.example.shopapp.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LanguageViewModel(app: Application) : AndroidViewModel(app) {

    private val dataStore = LanguageDataStore(app)

    val language = dataStore.languageFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, "fr")

    fun setLanguage(lang: String) {
        viewModelScope.launch {
            dataStore.saveLanguage(lang)
        }
    }
}
