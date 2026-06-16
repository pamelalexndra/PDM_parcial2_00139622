package com.pdmcourse2026.basictemplate.data.repositories

import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.Flow

interface OptionRepository {
    fun getOptions(): Flow<List<Opcion>>
    suspend fun voteOption(opcion: Opcion)
}