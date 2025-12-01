package com.music.dto

import com.music.serializers.UUIDSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Contextual
import java.util.UUID

@Serializable
data class TrackDTO(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID? = null,

    @SerialName("album_id")
    @Serializable(with = UUIDSerializer::class)
    val albumId: UUID,

    val title: String,

    @SerialName("duration_seconds")
    val duration: Int
)

