package com.music.models

import org.jetbrains.exposed.sql.Table

object AlbumTable : Table("albumes") {
    val id = uuid("id").autoGenerate()
    val artistId = uuid("artist_id") references ArtistTable.id
    val title = varchar("title", 150)
    val releaseYear = integer("release_year")

    override val primaryKey = PrimaryKey(id)
}