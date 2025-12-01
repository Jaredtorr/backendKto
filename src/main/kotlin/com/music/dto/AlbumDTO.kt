package com.music.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import java.util.UUID
import com.music.serializers.UUIDSerializer

@Serializable
data class AlbumDTO(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID? = null,

    @SerialName("artist_id")
    @Serializable(with = UUIDSerializer::class)
    val artistId: UUID,

    val title: String,

    @SerialName("release_year")
    val releaseYear: Int
)