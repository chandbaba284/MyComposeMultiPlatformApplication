package org.example.project.expect

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin

actual fun getNetworkClientEngine() : HttpClientEngine = Darwin.create()