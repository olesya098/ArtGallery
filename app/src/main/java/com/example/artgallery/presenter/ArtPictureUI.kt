package com.example.artgallery.presenter

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.artgallery.presenter.components.ArtGalleryGrid
import com.example.artgallery.presenter.components.TopBarNavigation


@Composable
fun ArtPictureUI(
    viewModel: GalleryViewModel = viewModel(),
    onArtClick: (Int) -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopBarNavigation(
                navigateBack = {},
                title = "Boards"
            )
        }

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (val currentState = state) {
                is GalleryUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is GalleryUiState.Error -> {
                    Text(
                        text = currentState.message,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                is GalleryUiState.Success -> {
                    ArtGalleryGrid(
                        artworks = currentState.artworks,
                        onArtClick = onArtClick,
                        onLoadMore = { viewModel.loadNextPage() }
                    )
                }
            }
        }
    }
}