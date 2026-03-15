package com.example.favoritecharacters

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.favoritecharacters.data.local.CharactersDao
import com.example.favoritecharacters.data.local.DatabaseProvider
import com.example.favoritecharacters.data.remote.repositories.CharactersRepository
import com.example.favoritecharacters.ui.navigation.AppNavHost
import com.example.favoritecharacters.ui.theme.FavoriteCharactersTheme

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val charactersDao = DatabaseProvider.getDatabase(applicationContext).charactersDao()
        val charactersRepository = CharactersRepository(charactersDao)
        enableEdgeToEdge()
        setContent {
            FavoriteCharactersTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            colors = topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                titleContentColor = MaterialTheme.colorScheme.primary
                            ),
                            title = { Text("Rick and Morty") }
                        )
                    }) { innerPadding ->
                    Box(
                        Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        AppNavHost(rememberNavController(), charactersRepository)
                    }
                }
            }
        }
    }
}