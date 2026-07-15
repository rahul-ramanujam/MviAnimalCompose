package com.rahulrv.mvianimalcompose.model

import com.rahulrv.mvianimalcompose.api.AnimalService

/**
 * Domain model - Animal
 * Expanded to include full API fields for detail screen
 * API: https://raw.githubusercontent.com/CatalinStefan/animalApi/master/animals.json
 * Supports: taxonomy, speed, diet, lifespan, etc.
 */
data class Animal(
    val name: String = "",
    val location: String = "",
    val image: String = "",
    val taxonomy: Taxonomy? = null,
    val speed: Speed? = null,
    val diet: String = "",
    val lifespan: String = ""
) {
    // Helper for full image URL
    val imageUrl: String
        get() = if (image.startsWith("http")) image else AnimalService.BASE_URL + image

    // High resolution - same base but we can request larger via coil size
    // For Astryx detail, we use same URL but render at larger size with higher quality
    val highResImageUrl: String
        get() = imageUrl

    // For Astryx categorical color mapping
    val categoryColorIndex: Int
        get() = (name.firstOrNull()?.code ?: 0).mod(8)
}

data class Taxonomy(
    val kingdom: String = "",
    val order: String = "",
    val family: String = ""
)

data class Speed(
    val metric: String = "",
    val imperial: String = ""
)
