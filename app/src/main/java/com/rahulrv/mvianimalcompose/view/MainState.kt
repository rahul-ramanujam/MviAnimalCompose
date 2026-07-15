package com.rahulrv.mvianimalcompose.view

import com.rahulrv.mvianimalcompose.model.Animal

/**
 * UI State for Animal list - modern MVVM with sealed interface
 *
 * Follows Astryx principles: explicit states, no hidden side-effects
 * Each state is a distinct visual representation handled by the UI layer.
 *
 * Modern Android Architecture guidance:
 * - Use sealed interface for UI state (exhaustive when)
 * - State is immutable and represents single source of truth
 * - ViewModel exposes StateFlow of this
 *
 * Kept MainState for backward compat but new code should use AnimalUiState
 */

sealed interface AnimalUiState {
    object Loading : AnimalUiState
    data class Success(val animals: List<Animal>) : AnimalUiState
    data class Error(val message: String) : AnimalUiState
    object Empty : AnimalUiState
}

// Legacy MainState - maps to AnimalUiState internally
sealed class MainState {
    object Idle : MainState()
    object Loading : MainState()
    data class Animals(val animals: List<Animal>) : MainState()
    data class Error(val error: String?) : MainState()
}

fun AnimalUiState.toLegacyState(): MainState = when (this) {
    is AnimalUiState.Loading -> MainState.Loading
    is AnimalUiState.Success -> MainState.Animals(this.animals)
    is AnimalUiState.Error -> MainState.Error(this.message)
    is AnimalUiState.Empty -> MainState.Animals(emptyList())
}

fun MainState.toUiState(): AnimalUiState = when (this) {
    is MainState.Loading -> AnimalUiState.Loading
    is MainState.Animals -> if (animals.isEmpty()) AnimalUiState.Empty else AnimalUiState.Success(animals)
    is MainState.Error -> AnimalUiState.Error(error ?: "Unknown error")
    is MainState.Idle -> AnimalUiState.Loading
}
