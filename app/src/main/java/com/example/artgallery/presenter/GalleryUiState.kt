package com.example.artgallery.presenter

import com.example.artgallery.domain.ArtWork

sealed interface GalleryUiState {
    data object Loading : GalleryUiState
    data class Success(val artworks: List<ArtWork>) : GalleryUiState
    data class Error(val message: String) : GalleryUiState
}