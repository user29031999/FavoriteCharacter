package com.example.favoritecharacters.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.favoritecharacters.data.remote.repositories.CharactersRepository
import com.example.favoritecharacters.ui.home.HomeScreen
import com.example.favoritecharacters.ui.home.HomeViewModel

@Composable
fun AppNavHost(
    appNavHostController: NavHostController,
    charactersRepository: CharactersRepository
) {
    NavHost(appNavHostController, startDestination = HomeScreenRoute) {
        composable<HomeScreenRoute> {
            val homeViewModel = HomeViewModel(charactersRepository)
            HomeScreen(homeViewModel)
        }
    }
}