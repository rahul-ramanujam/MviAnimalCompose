package com.rahulrv.mvianimalcompose.view

import com.rahulrv.mvianimalcompose.model.Animal

sealed interface MainState {
    data object Loading : MainState
    data class Animals(val animals: List<Animal>) : MainState
    data class Error(val message: String?) : MainState
}
