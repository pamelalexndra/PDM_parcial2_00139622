package com.pdmcourse2026.basictemplate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdmcourse2026.basictemplate.model.Opcion
import com.pdmcourse2026.basictemplate.screens.home.HomeScreen
import com.pdmcourse2026.basictemplate.screens.resultados.ResultadoScreen

@Composable
fun MainNavigation() {

    fun addToOrder(opcion: Opcion) {
        val index = order.indexOfFirst { it.producto.id == producto.id }
        if (index >= 0) order[index] = order[index].copy(cantidad = order[index].cantidad + 1)
        else order.add(OrderItem(producto, 1))
    }

    val backStack = rememberNavBackStack(Routes.Home)

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider = entryProvider {
        entry<Routes.Home> {
            HomeScreen(
                navigateToResultado = { backStack.add(Routes.Resultados) }
            )
        }
        entry<Routes.Resultados> {
            ResultadoScreen(
                navigateBack = { backStack.removeLastOrNull() }
            )
        }
    }
  )
}