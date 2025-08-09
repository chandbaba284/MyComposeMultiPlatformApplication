package org.example.project.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

object KoinHelper {
    private var isKoinStarted = false
    fun initKoin(config : KoinAppDeclaration? = null){
        if (isKoinStarted) return
        startKoin {
            if (config == null){
                config?.invoke(this)

            }
            modules(charactersModule, databaseModule)
            isKoinStarted = true
        }
    }
}
