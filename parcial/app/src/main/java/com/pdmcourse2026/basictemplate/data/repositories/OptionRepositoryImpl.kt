package com.pdmcourse2026.basictemplate.data.repositories

import com.pdmcourse2026.basictemplate.data.database.dao.OptionDao
import com.pdmcourse2026.basictemplate.model.Opcion
import com.pdmcourse2026.basictemplate.data.api.DTO.toModel
import com.pdmcourse2026.basictemplate.data.api.DTO.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OptionRepositoryImpl(
    private val optionDao: OptionDao
) : OptionRepository {

    override fun getOptions(): Flow<List<Opcion>> {
        return optionDao.getAllOptions().map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun voteOption(opcion: Opcion) {
        optionDao.updateOption(opcion.toEntity())
    }
}