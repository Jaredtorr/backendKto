package com.music.routes

import io.ktor.server.routing.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.http.*
import com.music.dto.AlbumDTO
import com.music.repository.AlbumRepository
import java.util.UUID

fun Route.albumRoutes() {
    val repo = AlbumRepository()

    route("/albums") {
        get {
            call.respond(repo.getAll())
        }

        post {
            try {
                val albumDTO = call.receive<AlbumDTO>()
                println("DEBUG: Recibido - $albumDTO")

                val created = repo.create(albumDTO)
                println("DEBUG: Creado - $created")

                call.respond(HttpStatusCode.Created, created)
            } catch (e: Exception) {
                println("ERROR: ${e.message}")
                e.printStackTrace()

                call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to (e.message ?: "Error desconocido"))
                )
            }
        }

        put("/{id}") {
            try {
                val id = UUID.fromString(call.parameters["id"])
                val albumDTO = call.receive<AlbumDTO>()
                val updated = repo.update(id, albumDTO)
                call.respond(mapOf("updated" to updated))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }

        delete("/{id}") {
            try {
                val id = UUID.fromString(call.parameters["id"])
                val deleted = repo.delete(id)
                call.respond(mapOf("deleted" to deleted))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to e.message))
            }
        }
    }
}