package com.music.repository

import com.music.dto.AlbumDTO
import com.music.models.AlbumTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.util.UUID

class AlbumRepository {
    fun getAll(): List<AlbumDTO> = transaction {
        AlbumTable.selectAll().map {
            AlbumDTO(
                it[AlbumTable.id],
                it[AlbumTable.artistId],
                it[AlbumTable.title],
                it[AlbumTable.releaseYear]
            )
        }
    }

    fun create(a: AlbumDTO): AlbumDTO = transaction {
        val insertedId = AlbumTable.insert {
            it[artistId] = a.artistId
            it[title] = a.title
            it[releaseYear] = a.releaseYear
        } get AlbumTable.id

        a.copy(id = insertedId)
    }

    fun update(id: UUID, a: AlbumDTO): Boolean = transaction {
        AlbumTable.update({ AlbumTable.id eq id }) {
            it[artistId] = a.artistId
            it[title] = a.title
            it[releaseYear] = a.releaseYear
        } > 0
    }

    fun delete(id: UUID): Boolean = transaction {
        AlbumTable.deleteWhere { AlbumTable.id eq id } > 0
    }
}