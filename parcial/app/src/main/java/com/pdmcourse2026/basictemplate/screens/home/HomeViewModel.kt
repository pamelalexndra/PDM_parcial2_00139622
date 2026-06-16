package com.pdmcourse2026.basictemplate.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepository
import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import com.pdmcourse2026.basictemplate.BasicTemplateApplication

class HomeViewModel(
    private val optionRepository: OptionRepository
) : ViewModel() {

    val opciones: StateFlow<List<Opcion>> = optionRepository.getOptions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _votedOptionId = MutableStateFlow<Int?>(null)
    val votedOptionId = _votedOptionId.asStateFlow()

    fun votar(opcion: Opcion) {
        viewModelScope.launch {
            try {
                val opcionVotada = opcion.copy(votes = opcion.votes + 1)
                optionRepository.voteOption(opcionVotada)
                _votedOptionId.value = opcion.id
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BasicTemplateApplication
                HomeViewModel(app.appProvider.provideOptionRepository())
            }
        }
    }
}