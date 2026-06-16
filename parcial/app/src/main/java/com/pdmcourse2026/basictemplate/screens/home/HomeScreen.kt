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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdmcourse2026.basictemplate.ui.components.ItemOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  navigateToResultado: () -> Unit,
  viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory)
) {
  val opciones by viewModel.opciones.collectAsStateWithLifecycle()
  val votedOptionId by viewModel.votedOptionId.collectAsStateWithLifecycle()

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
    Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 16.dp, vertical = 8.dp),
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