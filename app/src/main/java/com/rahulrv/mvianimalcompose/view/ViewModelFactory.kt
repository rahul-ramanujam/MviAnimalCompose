package com.rahulrv.mvianimalcompose.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.rahulrv.mvianimalcompose.api.AnimalApi
import com.rahulrv.mvianimalcompose.api.AnimalRepositoryImpl

/**
 * Factory - kept for backward compatibility
 * Modern code uses MainViewModel.Factory (viewModelFactory with initializer)
 * This class now delegates to new repository impl to keep compilation
 */
@Suppress("UNCHECKED_CAST")
class ViewModelFactory(private val api: AnimalApi) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(repository = AnimalRepositoryImpl(api)) as T
        }
        throw IllegalArgumentException("Unknown class name")
    }
}
