package org.example.project.domain

import org.example.project.Test
import org.example.project.data.Characters
import org.example.project.data.Results

interface CharactersRepository {
    suspend fun getAllCharacters() : List<Test>
}