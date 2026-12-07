package com.example.artgallery.presenter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.artgallery.presenter.components.ArtDetailContent

@Composable
fun ArtPictureDescription(
    pictureId: Int,
    viewModel: DetailViewModel = viewModel(),
    onBack: () -> Unit
) {
    LaunchedEffect(pictureId) {
        viewModel.loadArtOne(pictureId)
    }

    val state by viewModel.uiState.collectAsState()
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        when (val currentState = state) {
            is DetailUiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is DetailUiState.Error -> {
                Text(
                    text = currentState.message,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is DetailUiState.Success -> {
                ArtDetailContent(
                    currentState.artwork,
                    onBack = onBack
                )
            }
        }
    }

}