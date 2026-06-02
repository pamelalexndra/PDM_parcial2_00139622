package com.pdmcourse2026.basictemplate.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pdmcourse2026.basictemplate.data.repositories.OptionApiRepository
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepository
import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val optionRepository: OptionRepository = OptionApiRepository()

    private val _opciones = MutableStateFlow<List<Opcion>>(emptyList())
    val opciones = _opciones.asStateFlow()

    private val _loading = MutableStateFlow<Boolean>(false)
    val loading = _loading.asStateFlow()

    private val _refresh = MutableStateFlow<Boolean>(false)
    val refresh = _refresh.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _votedOptionId = MutableStateFlow<Int?>(null)
    val votedOptionId = _votedOptionId.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _error.value = null
            _loading.value = true
            optionRepository.getOptions()
                .onSuccess { opcion ->
                    _opciones.value = opcion
                }
                .onFailure { error ->
                    _error.value = "Ha ocurrido un error. Intenta nuevamente"
                }
            _loading.value = false
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _error.value = null
            _refresh.value = true

            optionRepository.getOptions()
                .onSuccess { opcion ->
                    _opciones.value = opcion
                }
                .onFailure { error ->
                    _error.value = "Ha ocurrido un error. Intenta refrescar la pagina"
                }
            _refresh.value = false
        }
    }

    fun votar(opcion: Opcion) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            optionRepository.voteOption(opcion)
                .onSuccess {
                    _votedOptionId.value = opcion.id
                }
                .onFailure { error ->
                    _error.value = "Error al registrar el voto. Intenta nuevamente."
                }
            _loading.value = false
        }
    }
}