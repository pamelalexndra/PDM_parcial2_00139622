package com.pdmcourse2026.basictemplate.data.api.DTO

import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.serialization.Serializable

@Serializable
data class CreatePostRequestDTO(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val votes: Int
)



