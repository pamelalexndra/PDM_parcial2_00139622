package com.pdmcourse2026.basictemplate.data.repositories

import io.ktor.http.ContentType
import com.pdmcourse2026.basictemplate.data.api.DTO.CreatePostRequestDTO
import com.pdmcourse2026.basictemplate.data.api.KtorClient
import com.pdmcourse2026.basictemplate.data.api.DTO.OptionDTO
import com.pdmcourse2026.basictemplate.data.api.DTO.toModel
import com.pdmcourse2026.basictemplate.model.Opcion

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import kotlinx.serialization.Serializable

@Serializable
data class VoteResponseDTO(val ok: Boolean, val message: String? = null)

class OptionApiRepository : OptionRepository {
    override suspend fun getOptions(): Result<List<Opcion>> {
        try {
            val response: List<OptionDTO> = KtorClient.client.get("options") {}.body()
            return Result.success(response.map { optionDTO -> optionDTO.toModel() })
        } catch (e: Exception) { return Result.failure(e) }
    }

    override suspend fun voteOption(opcion: Opcion): Result<Opcion> {
        try {
            val request = CreatePostRequestDTO(
                optionId = opcion.id
            )

            val response: VoteResponseDTO = KtorClient.client.post("vote") {
                header(HttpHeaders.ContentType, ContentType.Application.Json.toString())
                setBody(request)
            }.body()

            if (response.ok) {
                return Result.success(opcion)
            } else {
                return Result.failure(Exception(response.message ?: "Error al votar"))
            }
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}