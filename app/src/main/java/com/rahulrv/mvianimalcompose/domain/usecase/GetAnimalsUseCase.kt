package com.rahulrv.mvianimalcompose.domain.usecase

import com.rahulrv.mvianimalcompose.api.AnimalRepository
import com.rahulrv.mvianimalcompose.api.Result
import com.rahulrv.mvianimalcompose.model.Animal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Use case for fetching animals - part of domain layer in Clean Architecture
 * Encapsulates business logic, follows single responsibility.
 * MVVM calls this from ViewModel via coroutines.
 *
 * Uses Flow to support modern reactive patterns (can emit loading/success/error)
 */
class GetAnimalsUseCase(
    private val repository: AnimalRepository
) {
    suspend operator fun invoke(): Result<List<Animal>> {
        return repository.getAnimals()
    }

    // Alternative Flow version for reactive UI - emits Loading then result
    fun asFlow(): Flow<Result<List<Animal>>> = flow {
        emit(Result.Loading)
        emit(repository.getAnimals())
    }
}
