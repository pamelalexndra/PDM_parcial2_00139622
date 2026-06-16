package com.pdmcourse2026.basictemplate.data.api.DTO

import com.pdmcourse2026.basictemplate.data.database.entities.OptionEntity
import com.pdmcourse2026.basictemplate.model.Opcion

fun OptionDTO.toModel() : Opcion {
    return Opcion(
        id = id,
        name = name,
        imageUrl = imageUrl,
        votes = votes
    )
}

fun OptionEntity.toModel(): Opcion {
    return Opcion(id = id, name = name, imageUrl = imageUrl, votes = votes)
}

fun Opcion.toEntity(): OptionEntity {
    return OptionEntity(id = id, name = name, imageUrl = imageUrl, votes = votes)
}
