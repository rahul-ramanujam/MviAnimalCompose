package com.rahulrv.mvianimalcompose.api

import com.rahulrv.mvianimalcompose.model.Animal
import retrofit2.http.GET

/**
 * Animal API - data source for Astryx-modernized app
 * Follows modern Android architecture: Retrofit interface is pure data layer
 */
interface AnimalApi {
    @GET("animals.json")
    suspend fun getAnimals(): List<Animal>
}
