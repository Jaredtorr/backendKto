package com.music.routes
import io.ktor.server.routing.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.music.dto.TrackDTO
import com.music.repository.TrackRepository
import java.util.UUID

fun Route.trackRoutes() {
    val repo = TrackRepository()

    route("/tracks") {
        get {
            call.respond(repo.getAll())
        }

        post {
            val body = call.receive<TrackDTO>()
            call.respond(repo.create(body))
        }

        put("/{id}") {
            val id = UUID.fromString(call.parameters["id"])
            val body = call.receive<TrackDTO>()
            call.respond(mapOf("updated" to repo.update(id, body)))
        }

        delete("/{id}") {
            val id = UUID.fromString(call.parameters["id"])
            call.respond(mapOf("deleted" to repo.delete(id)))
        }
    }
}
