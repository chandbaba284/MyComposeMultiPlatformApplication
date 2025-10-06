package org.example.project.domain


interface CharactersRepository {
    suspend fun getAllCharacters() : List<org.example.project.Characters>
    suspend fun getCharactersById(characterId : Long) : List<org.example.project.Characters>
}