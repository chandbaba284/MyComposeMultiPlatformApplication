package org.example.project.di

import app.cash.sqldelight.db.SqlDriver
import org.example.project.AppDatabase
import org.example.project.expect.createDriver
import org.koin.dsl.module

val databaseModule = module {
    single<SqlDriver> {
        createDriver()
    }

    single {
        AppDatabase(get())
    }

    single {
        get<AppDatabase>().charactersQueries
    }
}