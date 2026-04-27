package com.example.rickymorty

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SplashScreen(onNavigationNext: () -> Unit) {
    val viewModel: SplashViewModel = viewModel()
    LaunchedEffect(Unit) {
        viewModel.navigateToCharacters.collect {
            onNavigationNext()
        }
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_rick),
            contentDescription = stringResource(id = R.string.splash_image_description),
            modifier = Modifier.size(200.dp)
        )
    }
}