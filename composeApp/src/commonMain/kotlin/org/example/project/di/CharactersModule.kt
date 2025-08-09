package org.example.project.di

import org.example.project.data.ApiService
import org.example.project.domain.CharactersRepository
import org.example.project.presentation.CharactersViewModel
import org.example.project.domain.CharactersRepositoryImpl
import org.example.project.expect.getNetworkClientEngine
import org.koin.core.module.Module
import org.koin.dsl.module

val charactersModule: Module = module {
    single { getNetworkClientEngine() }
    single { ApiService(get()) }
    single<CharactersRepository> { CharactersRepositoryImpl(get(),get()) }
    single { CharactersViewModel(get()) }
}
