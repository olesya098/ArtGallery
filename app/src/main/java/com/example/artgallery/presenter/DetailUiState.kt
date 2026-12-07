package com.example.artgallery.presenter

import com.example.artgallery.domain.ArtWork

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val artwork: ArtWork) : DetailUiState
    data class Error(val message: String) : DetailUiState
}