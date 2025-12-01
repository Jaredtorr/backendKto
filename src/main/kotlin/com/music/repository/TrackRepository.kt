package com.music.repository

import com.music.dto.TrackDTO
import com.music.models.TrackTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.util.UUID

class TrackRepository {

    fun getAll(): List<TrackDTO> = transaction {
        TrackTable.selectAll().map {
            TrackDTO(
                it[TrackTable.id],
                it[TrackTable.albumId],
                it[TrackTable.title],
                it[TrackTable.duration]
            )
        }
    }

    fun create(t: TrackDTO): TrackDTO = transaction {
        try {
            println("➡️ INSERTANDO TRACK:")
            println(t)

            val id = UUID.randomUUID()

            TrackTable.insert {
                it[TrackTable.id] = id
                it[albumId] = t.albumId
                it[title] = t.title
                it[duration] = t.duration
            }

            println("🟢 INSERT OK — Nuevo ID: $id")

            TrackDTO(
                id = id,
                albumId = t.albumId,
                title = t.title,
                duration = t.duration
            )

        } catch (e: Exception) {
            println("🔴 ERROR EN TrackRepository.create():")
            e.printStackTrace()
            throw e
        }
    }

    fun update(id: UUID, t: TrackDTO): Boolean = transaction {
        TrackTable.update({ TrackTable.id eq id }) {
            it[albumId] = t.albumId
            it[title] = t.title
            it[duration] = t.duration
        } > 0
    }

    fun delete(id: UUID): Boolean = transaction {
        TrackTable.deleteWhere { TrackTable.id eq id } > 0
    }
}
