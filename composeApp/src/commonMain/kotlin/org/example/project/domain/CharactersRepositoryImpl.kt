package org.example.project.domain

import org.example.project.Characters
import org.example.project.CharactersQueries
import org.example.project.data.ApiService

class CharactersRepositoryImpl(
    private val apiService: ApiService,
    private val characterqueries: CharactersQueries

) : CharactersRepository {
    override suspend fun getAllCharacters(): List<Characters> {
        val remoteResults = apiService.getPosts().results
        remoteResults.forEach { result ->
            characterqueries.insertOrReplace(
                result.id?.toLong() ?: 0,
                result.name,
                result.status,
                result.species,
                result.type,
                result.gender,
                result.origin?.toString(),
                result.location?.toString(),
                result.image,
                result.url,
                result.created

            )
        }
        return characterqueries.selectAll().executeAsList()
    }

    override suspend fun getCharactersById(characterId : Long): List<Characters> {
      return characterqueries.selectAllById(characterId).executeAsList()
    }
}