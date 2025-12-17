package com.example.paging

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.gson.gson

object KtorClientInstance {
    val cilent = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            gson()
        }

    }
}
