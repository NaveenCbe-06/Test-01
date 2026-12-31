package com.craftora.app.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * User profile metadata and appearance preference store.
 * Defaults to Craftora's signature earthy dark theme; user can toggle freely.
 */
interface UserPreferencesRepository {
    val darkThemeEnabled: StateFlow<Boolean>
    val displayName: StateFlow<String>
    val learnerBio: StateFlow<String>

    fun setDarkTheme(enabled: Boolean)
    fun updateProfile(name: String, bio: String)
}

object InMemoryUserPreferencesRepository : UserPreferencesRepository {
    private val _darkThemeEnabled = MutableStateFlow(true)
    override val darkThemeEnabled: StateFlow<Boolean> = _darkThemeEnabled.asStateFlow()

    private val _displayName = MutableStateFlow("Craftora Learner")
    override val displayName: StateFlow<String> = _displayName.asStateFlow()

    private val _learnerBio = MutableStateFlow("Exploring India's living craft heritage")
    override val learnerBio: StateFlow<String> = _learnerBio.asStateFlow()

    override fun setDarkTheme(enabled: Boolean) {
        _darkThemeEnabled.value = enabled
    }

    override fun updateProfile(name: String, bio: String) {
        val cleanName = name.trim()
        val cleanBio = bio.trim()
        if (cleanName.isNotEmpty()) {
            _displayName.value = cleanName
        }
        if (cleanBio.isNotEmpty()) {
            _learnerBio.value = cleanBio
        }
    }
}
