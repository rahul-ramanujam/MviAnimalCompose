package com.rahulrv.mvianimalcompose.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Network layer singleton - provides Retrofit instance
 * Part of data layer in modern architecture
 * Uses lazy initialization and is injected via constructor (manual DI for simplicity)
 */
object AnimalService {

    const val BASE_URL = "https://raw.githubusercontent.com/CatalinStefan/animalApi/master/"
    const val IMAGE_BASE_URL = BASE_URL

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: AnimalApi by lazy {
        retrofit.create(AnimalApi::class.java)
    }

    fun provideApi(): AnimalApi = api
}
