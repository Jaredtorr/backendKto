package com.music.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import com.music.serializers.UUIDSerializer
import java.util.UUID

@Serializable
data class ArtistDTO(
    @Serializable(with = UUIDSerializer::class)
    val id: UUID? = null,

    val name: String,

    val genre: String? = null
)
