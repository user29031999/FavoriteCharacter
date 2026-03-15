package com.example.favoritecharacters.model

import com.example.favoritecharacters.data.remote.dto.Location
import com.example.favoritecharacters.data.remote.dto.Origin

data class Character(
    val episode: List<String>,
    val gender: String,
    val id: Int,
    val image: String,
    //val location: Location,
    val name: String,
    //val origin: Origin,
    val species: String,
    val status: String,
    val type: String,
    val url: String,
    var isFavorite: Boolean = false
)
