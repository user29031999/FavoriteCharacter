package com.example.favoritecharacters.data.remote

import com.example.favoritecharacters.data.remote.dto.ResponseDto
import retrofit2.http.GET

interface ApiService {
    @GET("character")
    suspend fun fetchCharacters(): ResponseDto
}