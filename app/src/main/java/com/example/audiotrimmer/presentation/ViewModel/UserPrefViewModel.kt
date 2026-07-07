package com.example.audiotrimmer.presentation.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audiotrimmer.Constant.Colors
import com.example.audiotrimmer.domain.UseCases.userPref.UserPrefUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserPrefViewModel @Inject constructor(
    private val userPrefUseCase: UserPrefUseCase
) : ViewModel() {

    private val _themeSelection = MutableStateFlow(Colors.ORANGETHEME)
    val themeSelection = _themeSelection.asStateFlow()

    private val _onboardingCompleted = MutableStateFlow(false)
    val onboardingCompleted = _onboardingCompleted.asStateFlow()

    init {
        observeThemeSelection()
        observeOnboardingCompleted()
    }

    private fun observeThemeSelection() {
        viewModelScope.launch(Dispatchers.IO) {
            userPrefUseCase.getThemeSelection().collect { currentTheme ->
                _themeSelection.value = currentTheme
            }
        }
    }

    private fun observeOnboardingCompleted() {
        viewModelScope.launch(Dispatchers.IO) {
            userPrefUseCase.getOnboardingCompleted().collect { completed ->
                _onboardingCompleted.value = completed
            }
        }
    }

    fun updateThemeSelection(theme: String) {
        _themeSelection.value = theme
        viewModelScope.launch(Dispatchers.IO) {
            userPrefUseCase.updateThemeSelection(theme = theme)
        }
    }

    fun completeOnboarding() {
        _onboardingCompleted.value = true
        viewModelScope.launch(Dispatchers.IO) {
            userPrefUseCase.completeOnboarding()
        }
    }
}