package com.example.artgallery.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.artgallery.domain.ArtRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GalleryViewModel(
    private val repository: ArtRepository = ArtRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow<GalleryUiState>(GalleryUiState.Loading)
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    private var nextPage = 1
    private var isLoadingMore: Boolean = false
    private var endReached: Boolean = false

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        if (isLoadingMore || endReached) return
        isLoadingMore = true
        viewModelScope.launch {
            val oldList = (_uiState.value as? GalleryUiState.Success)?.artworks ?: emptyList()
            repository.getArtPictures(nextPage)
                .onSuccess { page ->
                    endReached = !page.hasMore
                    _uiState.value =
                        GalleryUiState.Success(((oldList + page.artworks).distinctBy { it.id }))
                    nextPage++
                    isLoadingMore = false
                    if (page.artworks.isEmpty() && page.hasMore){
                        loadNextPage()
                    }
                }
                .onFailure {
                    if (oldList.isEmpty()) {
                        _uiState.value = GalleryUiState.Error(
                            it.message ?: "Ошибка загрузки данных"
                        )
                    }
                    isLoadingMore = false
                }
        }
    }
}