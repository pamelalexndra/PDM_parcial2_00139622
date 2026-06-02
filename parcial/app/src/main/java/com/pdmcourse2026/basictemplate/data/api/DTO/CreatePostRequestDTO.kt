package com.pdmcourse2026.basictemplate.data.api.DTO

import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.serialization.Serializable

@Serializable
data class CreatePostRequestDTO(
    val optionId: Int
)



