package com.pdmcourse2026.basictemplate.screens.resultados

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.pdmcourse2026.basictemplate.BasicTemplateApplication
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepository
import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class ResultadosViewModel(
    private val optionRepository: OptionRepository
) : ViewModel() {

    val opciones: StateFlow<List<Opcion>> = optionRepository.getOptions()
        .map { lista -> lista.sortedByDescending { it.votes } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BasicTemplateApplication
                ResultadosViewModel(app.appProvider.provideOptionRepository())
            }
        }
    }
}