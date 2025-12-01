
package com.music.repository
import com.music.dto.ArtistDTO
import com.music.models.ArtistTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import java.util.UUID

class ArtistRepository {
    fun getAll(): List<ArtistDTO> = transaction {
        ArtistTable.selectAll().map {
            ArtistDTO(it[ArtistTable.id], it[ArtistTable.name], it[ArtistTable.genre])
        }
    }

    fun create(a: ArtistDTO): ArtistDTO = transaction {
        val id = UUID.randomUUID()
        ArtistTable.insert {
            it[ArtistTable.id] = id
            it[name] = a.name
            it[genre] = a.genre
        }
        a.copy(id=id)
    }

    fun update(id:UUID, a:ArtistDTO): Boolean = transaction {
        ArtistTable.update({ArtistTable.id eq id}) {
            it[name]=a.name; it[genre]=a.genre
        } > 0
    }

    fun delete(id:UUID): Boolean = transaction {
        ArtistTable.deleteWhere { ArtistTable.id eq id } > 0
    }
}
