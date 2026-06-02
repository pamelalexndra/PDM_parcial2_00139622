package com.pdmcourse2026.basictemplate.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.ui.components.ItemOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  navigateToResultado: () -> Unit,
  viewModel: HomeViewModel = viewModel()
) {
  val opciones by viewModel.opciones.collectAsState()
  val loading by viewModel.loading.collectAsState()
  val error by viewModel.error.collectAsState()
  val refresh by viewModel.refresh.collectAsState()
  val votedOptionId by viewModel.votedOptionId.collectAsState()

  val darkBlue = Color(0xFF3B3285)
  val bgColor = Color(0xFFF5F5F5)

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("RankeUCA · Votá", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = darkBlue,
          titleContentColor = Color.White
        )
      )
    },
    bottomBar = {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(bgColor)
          .padding(16.dp)
      ) {
        Button(
          onClick = navigateToResultado,
          enabled = votedOptionId != null,
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
        ) {
          Text(
            text = "Ir a resultados →",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 4.dp)
          )
        }
      }
    },
    containerColor = bgColor
  ) { innerPadding ->
    when {
      loading -> {
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
          CircularProgressIndicator(color = darkBlue)
        }
      }

      error != null -> {
        Column(
          modifier = Modifier.fillMaxSize().padding(innerPadding),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.CenterVertically)
        ) {
          Text(text = "$error", textAlign = TextAlign.Center)
          Button(
            onClick = { viewModel.load() },
            colors = ButtonDefaults.buttonColors(containerColor = darkBlue)
          ) {
            Text(text = "Reintentar")
          }
        }
      }

      else -> {
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
          PullToRefreshBox(
            isRefreshing = refresh,
            onRefresh = { viewModel.refresh() },
            modifier = Modifier.weight(1f).padding(horizontal = 16.dp, vertical = 8.dp)
          ) {
            LazyColumn(
              modifier = Modifier.fillMaxSize(),
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              items(opciones) { opcion ->
                ItemOption(
                  opcion = opcion,
                  isSelected = votedOptionId == opcion.id,
                  onClick = { viewModel.votar(opcion) }
                )
              }
            }
          }
        }
      }
    }
  }
}