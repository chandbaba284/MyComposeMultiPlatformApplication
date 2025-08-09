package org.example.project.expect

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import org.example.project.AppDatabase

actual fun createDriver(): SqlDriver =
    NativeSqliteDriver(AppDatabase.Schema, "app.db")
