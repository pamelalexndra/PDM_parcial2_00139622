package com.pdmcourse2026.basictemplate.data.repositories

import com.pdmcourse2026.basictemplate.model.Opcion

interface OptionRepository {
    suspend fun getOptions(): Result<List<Opcion>>
    suspend fun voteOption(opcion: Opcion): Result<Opcion>
}