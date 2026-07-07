package com.example.audiotrimmer.data.userPref

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.audiotrimmer.Constant.Colors
import com.example.audiotrimmer.Constant.UserPrefStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(UserPrefStore.userPrefrenceStoreName)

class UserPrefrenceStore @Inject constructor(private val context: Context
) {
    companion object{
        val THEME_SELECTION = stringPreferencesKey(UserPrefStore.THEME_SELECTION)
        val ONBOARDING_COMPLETED = booleanPreferencesKey(UserPrefStore.ONBOARDING_COMPLETED)
    }

    val themeSelection: Flow<String> = context.dataStore.data.map {
        it[THEME_SELECTION] ?: Colors.ORANGETHEME
    }

    val onboardingCompleted: Flow<Boolean> = context.dataStore.data.map {
        it[ONBOARDING_COMPLETED] ?: false
    }

    suspend fun updateThemeSelection(theme: String){
        context.dataStore.edit {
            it[THEME_SELECTION] = theme
        }
    }

    suspend fun completeOnboarding(){
        context.dataStore.edit {
            it[ONBOARDING_COMPLETED] = true
        }
    }
}