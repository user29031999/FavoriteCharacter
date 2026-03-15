package com.example.favoritecharacters.data.remote.repositories

import com.example.favoritecharacters.data.local.CharactersDao
import com.example.favoritecharacters.data.local.DatabaseProvider
import com.example.favoritecharacters.data.local.entities.CharacterEntity
import com.example.favoritecharacters.data.remote.RetrofitClient
import com.example.favoritecharacters.data.remote.dto.ResponseDto
import com.example.favoritecharacters.model.Character
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow

class CharactersRepository(val charactersDao: CharactersDao) {
    suspend fun fetchCharacters(): List<Character> = coroutineScope {
        try {
            val response = RetrofitClient.api.fetchCharacters()
            val characters = response.results
            val favoriteCharacters = charactersDao.getCharacters().map { it.id }

            return@coroutineScope characters.map { result ->
                Character(
                    episode = result.episode,
                    gender = result.gender,
                    id = result.id,
                    image = result.image,
                    name = result.name,
                    species = result.species,
                    status = result.status,
                    type = result.type,
                    url = result.url,
                    isFavorite = favoriteCharacters.contains(result.id)
                )
            }
        } catch (e: Exception) {
            val favoriteCharacters = charactersDao.getCharacters()

            return@coroutineScope favoriteCharacters.map { result ->
                Character(
                    episode = emptyList(),
                    gender = result.gender,
                    id = result.id,
                    image = result.image,
                    name = result.name,
                    species = result.species,
                    status = result.status,
                    type = result.type,
                    url = result.url,
                    isFavorite = true
                )
            }
        }
    }

    suspend fun setFavoriteCharacter(favoriteCharacter: Character) {
        charactersDao.insertCharacter(
            CharacterEntity(
                gender = favoriteCharacter.gender,
                id = favoriteCharacter.id,
                image = favoriteCharacter.image,
                name = favoriteCharacter.name,
                species = favoriteCharacter.species,
                status = favoriteCharacter.status,
                type = favoriteCharacter.type,
                url = favoriteCharacter.url
            )
        )
    }

    suspend fun removeFavoriteCharacter(favoriteCharacter: Character) {
        charactersDao.deleteCharacter(
            CharacterEntity(
                gender = favoriteCharacter.gender,
                id = favoriteCharacter.id,
                image = favoriteCharacter.image,
                name = favoriteCharacter.name,
                species = favoriteCharacter.species,
                status = favoriteCharacter.status,
                type = favoriteCharacter.type,
                url = favoriteCharacter.url
            )
        )
    }
}