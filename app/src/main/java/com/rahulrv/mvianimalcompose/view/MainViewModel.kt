package com.rahulrv.mvianimalcompose.view

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rahulrv.mvianimalcompose.api.AnimalRepository
import com.rahulrv.mvianimalcompose.api.AnimalRepositoryImpl
import com.rahulrv.mvianimalcompose.api.AnimalService
import com.rahulrv.mvianimalcompose.api.Result
import com.rahulrv.mvianimalcompose.domain.usecase.GetAnimalsUseCase
import com.rahulrv.mvianimalcompose.model.Animal
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch

/**
 * Modern MVVM ViewModel following Android architecture best practices
 *
 * Astryx-inspired improvements:
 * - Auto-loads data on init (no fetch button needed)
 * - Exposes immutable StateFlow for UI (single source of truth)
 * - Uses Repository + UseCase pattern (Clean Architecture)
 * - Coroutines for async with proper dispatcher handling
 * - Sealed UI state for exhaustive handling in Compose
 * - Handles navigation state for detail screen
 *
 * Modern Android checklist:
 * ✅ MVVM, ✅ Kotlin, ✅ Coroutines (viewModelScope, Flow, Dispatchers.IO), ✅ StateFlow
 * ✅ Repository Pattern, ✅ UseCase, ✅ Manual DI via Factory
 * ✅ Error handling with Result wrapper
 * ✅ Navigation state management
 */

class MainViewModel(
    private val repository: AnimalRepository = AnimalRepositoryImpl(AnimalService.api)
) : ViewModel() {

    private val getAnimalsUseCase = GetAnimalsUseCase(repository)

    // Modern: StateFlow for UI - the primary source
    private val _uiState = MutableStateFlow<AnimalUiState>(AnimalUiState.Loading)
    val uiState: StateFlow<AnimalUiState> = _uiState.asStateFlow()

    // Navigation: selected animal for detail screen
    private val _selectedAnimal = MutableStateFlow<Animal?>(null)
    val selectedAnimal: StateFlow<Animal?> = _selectedAnimal.asStateFlow()

    // Legacy: kept for backward compat
    val userIntent = Channel<MainIntent>(Channel.UNLIMITED)
    private var _state = mutableStateOf<MainState>(MainState.Idle)
    val state = _state

    init {
        handleIntent()
        loadAnimals()
    }

    private fun handleIntent() {
        viewModelScope.launch {
            userIntent.consumeAsFlow().collect { intent ->
                when (intent) {
                    is MainIntent.FetchAnimals -> loadAnimals()
                }
            }
        }
    }

    fun loadAnimals() {
        viewModelScope.launch {
            _uiState.value = AnimalUiState.Loading
            _state.value = MainState.Loading

            when (val result = getAnimalsUseCase()) {
                is Result.Success -> {
                    _uiState.value = if (result.data.isEmpty()) {
                        AnimalUiState.Empty
                    } else {
                        AnimalUiState.Success(result.data)
                    }
                    _state.value = MainState.Animals(result.data)
                }
                is Result.Error -> {
                    val msg = result.message ?: "Unknown error"
                    _uiState.value = AnimalUiState.Error(msg)
                    _state.value = MainState.Error(msg)
                }
                is Result.Loading -> {
                    _uiState.value = AnimalUiState.Loading
                    _state.value = MainState.Loading
                }
            }
        }
    }

    fun retry() = loadAnimals()
    fun refresh() = loadAnimals()

    // Navigation actions for detail screen
    fun selectAnimal(animal: Animal) {
        _selectedAnimal.value = animal
    }

    fun clearSelection() {
        _selectedAnimal.value = null
    }

    fun onBackFromDetail() {
        clearSelection()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                MainViewModel(repository = AnimalRepositoryImpl(AnimalService.api))
            }
        }
    }
}
