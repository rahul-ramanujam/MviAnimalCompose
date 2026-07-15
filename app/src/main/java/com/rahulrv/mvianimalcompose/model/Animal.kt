package com.rahulrv.mvianimalcompose.model

data class Animal(
    val name: String = "",
    val taxonomy: Taxonomy = Taxonomy(),
    val location: String = "",
    val speed: Speed = Speed(),
    val diet: String = "",
    val lifespan: String = "",
    val image: String = ""
)

data class Taxonomy(
    val kingdom: String = "",
    val order: String = "",
    val family: String = ""
)

data class Speed(
    val metric: String = "",
    val imperial: String = ""
)
