package com.example.favoritecharacters.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.favoritecharacters.ui.common.UiState

@Composable
fun HomeScreen(homeViewModel: HomeViewModel) {
    val homeUiState by homeViewModel.homeUiState.collectAsState()

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (homeUiState) {
            is UiState.Error<*> -> {
                Text((homeUiState as UiState.Error<*>).message)
            }

            UiState.Loading -> {
                CircularProgressIndicator()
            }

            is UiState.Success<*> -> {
                val characters = (homeUiState as UiState.Success).data
                LazyColumn(Modifier.fillMaxSize()) {
                    items(characters) { character ->
                        Card(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Card(
                                    Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                ) {
                                    AsyncImage(
                                        model = character.image,
                                        contentDescription = "${character.name} image"
                                    )
                                }
                                Column(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                        .weight(2f)
                                ) {
                                    Text(
                                        character.name,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text("Species: ${character.species}")
                                    Text("Type: ${character.type}")
                                    Text("Status: ${character.status}")
                                }
                                Switch(
                                    modifier = Modifier.weight(1f),
                                    checked = character.isFavorite,
                                    onCheckedChange = {
                                        homeViewModel.favoriteChanged(character, it)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}