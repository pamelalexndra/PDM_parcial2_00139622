package com.pdmcourse2026.basictemplate.data.api.DTO

import kotlinx.serialization.Serializable

@Serializable
data class OptionDTO(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val votes: Int
)