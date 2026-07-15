package com.rahulrv.mvianimalcompose.api

import com.rahulrv.mvianimalcompose.model.Animal
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

/**
 * Modern repository layer following MVVM + Clean Architecture
 *
 * Separation:
 * - Interface defines contract (domain-facing)
 * - Implementation handles data sources, error mapping, coroutine dispatchers
 * - Follows single source of truth and repository pattern from Android docs
 */

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable, val message: String? = exception.localizedMessage) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

interface AnimalRepository {
    suspend fun getAnimals(): Result<List<Animal>>
}

class AnimalRepositoryImpl(
    private val api: AnimalApi
) : AnimalRepository {

    override suspend fun getAnimals(): Result<List<Animal>> = withContext(Dispatchers.IO) {
        try {
            val animals = api.getAnimals()
            if (animals.isEmpty()) {
                Result.Success(emptyList())
            } else {
                Result.Success(animals)
            }
        } catch (e: IOException) {
            Result.Error(e, "Network error. Please check your connection.")
        } catch (e: Exception) {
            Result.Error(e, e.localizedMessage ?: "Failed to load animals")
        }
    }
}

// Legacy class kept for Factory compatibility, now delegates to new impl
class AnimalRepositoryLegacy(private val api: AnimalApi) {
    suspend fun getAnimals() = api.getAnimals()
}

// Type alias for backward compatibility during transition; new code uses interface
typealias AnimalRepositoryCompat = AnimalRepositoryImpl
