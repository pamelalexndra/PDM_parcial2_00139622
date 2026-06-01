package com.pdmcourse2026.basictemplate.screens.home

import android.R.attr.onClick
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextAlign
import com.pdmcourse2026.basictemplate.ui.components.ItemOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  navigateToResultado: () -> Unit,
  viewModel: HomeViewModel = viewModel(),
  onAgregar:() -> Unit
) {

  val opciones by viewModel.opciones.collectAsState()
  val loading by viewModel.loading.collectAsState()
  val error by viewModel.error.collectAsState()
  val refresh by viewModel.refresh.collectAsState()


  when {
    loading -> {
      Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
      }
    }

    error != null -> {
      Column( modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
          12.dp,
          alignment = Alignment.CenterVertically
        )
      ) {
        Text(text = "${error}", textAlign = TextAlign.Center)
        Button( onClick = { viewModel.load() } ) { Text(text = "Reintentar") }
      }
    }

    else -> {
      PullToRefreshBox(
        isRefreshing = refresh,
        onRefresh = { viewModel.refresh() },
        modifier = Modifier.fillMaxSize().padding(12.dp))
      {
        LazyColumn(
          modifier = Modifier.fillMaxSize(),
          verticalArrangement = Arrangement.spacedBy(8.dp) ) {
          items(opciones) { opcion ->
            ItemOption(opcion = opcion),
            onClick = { onAgregar() }
          }
        }
      }

      Button(
        onClick = navigateToResultado,
        modifier = Modifier.padding(16.dp)
      ) {
        Text(text = "Ver resultados")
      }
    }
  }
}
