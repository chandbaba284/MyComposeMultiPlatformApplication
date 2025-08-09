package org.example.project.domain

import org.example.project.Test
import org.example.project.TestQueries
import org.example.project.data.ApiService
import org.example.project.data.Results

class CharactersRepositoryImpl(
    private val apiService: ApiService,
    private val resultsDao: TestQueries

) : CharactersRepository {
    override suspend fun getAllCharacters(): List<Test> {
        val remoteResults = apiService.getPosts().results

        // Save to local database
        remoteResults.forEach { result ->
            resultsDao.insertOrReplace(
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
        return resultsDao.selectAll().executeAsList()

    }
}