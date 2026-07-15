package com.rahulrv.mvianimalcompose.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.rahulrv.mvianimalcompose.api.AnimalRepository
import com.rahulrv.mvianimalcompose.api.AnimalService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repo: AnimalRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<MainState>(MainState.Loading)
    val uiState: StateFlow<MainState> = _uiState.asStateFlow()

    init {
        fetchAnimals()
    }

    fun retry() {
        fetchAnimals()
    }

    private fun fetchAnimals() {
        viewModelScope.launch {
            _uiState.value = MainState.Loading
            _uiState.value = try {
                MainState.Animals(repo.getAnimals())
            } catch (e: Exception) {
                MainState.Error(e.localizedMessage)
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                MainViewModel(repo = AnimalRepository(AnimalService.api))
            }
        }
    }
}
