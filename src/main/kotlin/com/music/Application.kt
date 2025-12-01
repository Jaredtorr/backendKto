package com.music

import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*   // <-- IMPORT NECESARIO
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

import com.music.config.DatabaseConfig
import com.music.routes.artistRoutes
import com.music.routes.albumRoutes
import com.music.routes.trackRoutes

fun main() {
    // Conectar la base de datos
    DatabaseConfig.connect()

    embeddedServer(Netty, port = 8081, host = "0.0.0.0") {

        install(ContentNegotiation) {
            json()
        }

        routing {
            artistRoutes()
            albumRoutes()
            trackRoutes()
        }

    }.start(wait = true)
}
