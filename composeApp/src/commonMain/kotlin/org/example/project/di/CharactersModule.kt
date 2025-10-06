package org.example.project.di

import org.example.project.data.ApiService
import org.example.project.domain.CharactersRepository
import org.example.project.presentation.viewmodel.CharactersViewModel
import org.example.project.domain.CharactersRepositoryImpl
import org.example.project.expect.CharacterDetailStrings
import org.example.project.expect.getNetworkClientEngine
import org.example.project.presentation.viewmodel.CharacterDetailsViewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val charactersModule: Module = module {
    single { getNetworkClientEngine() }
    single { ApiService(get()) }
    single<CharactersRepository> { CharactersRepositoryImpl(get(),get()) }
    single { CharactersViewModel(get()) }
    single { CharacterDetailsViewModel(get()) }
}
