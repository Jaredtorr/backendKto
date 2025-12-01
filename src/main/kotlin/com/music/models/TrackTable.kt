
package com.music.models
import org.jetbrains.exposed.sql.Table

object TrackTable: Table("tracks") {
    val id = uuid("id").autoGenerate().uniqueIndex()
    val albumId = uuid("album_id") references AlbumTable.id
    val title = varchar("title",150)
    val duration = integer("duration_seconds")
    override val primaryKey = PrimaryKey(id)
}
