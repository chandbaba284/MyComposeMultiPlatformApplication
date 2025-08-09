package org.example.project.expect

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp

actual fun getNetworkClientEngine() : HttpClientEngine = OkHttp.create()