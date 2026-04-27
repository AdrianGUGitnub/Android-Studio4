package com.example.rickymorty

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

private const val SPLASH = "splash"
private const val CHARACTERS = "characters"
@Composable
fun RickYMorty() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = SPLASH) {
        composable(SPLASH) {
            SplashScreen(onNavigationNext = {
                navController.navigate(CHARACTERS) {
                    popUpTo(SPLASH) { inclusive = true }
                }
            })
        }
        composable(CHARACTERS) {
            CharactersScreen()
        }
    }
}