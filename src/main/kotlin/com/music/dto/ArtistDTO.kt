
package com.music.dto
import kotlinx.serialization.Serializable
import java.util.UUID
import kotlinx.serialization.Contextual

@Serializable
data class ArtistDTO(
    @Contextual val id: UUID? = null,
    val name: String,
    val genre: String?
)
