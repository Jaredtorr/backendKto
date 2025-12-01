
package com.music.routes
import io.ktor.server.routing.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import com.music.dto.ArtistDTO
import com.music.repository.ArtistRepository
import java.util.UUID

fun Route.artistRoutes() {
    val repo = ArtistRepository()

    route("/artists") {
        get { call.respond(repo.getAll()) }
        post { call.respond(repo.create(call.receive())) }
        put("/{id}") {
            val id = UUID.fromString(call.parameters["id"])
            call.respond(mapOf("updated" to repo.update(id, call.receive())))
        }
        delete("/{id}") {
            val id = UUID.fromString(call.parameters["id"])
            call.respond(mapOf("deleted" to repo.delete(id)))
        }
    }
}
