package com.example.artgallery.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.artgallery.domain.ArtRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val repository: ArtRepository = ArtRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun loadArtOne(id: Int){
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            repository.getArtPictureById(id)
                .onSuccess {
                    _uiState.value = DetailUiState.Success(it)
                }
                .onFailure {
                    _uiState.value = DetailUiState.Error(
                        it.message ?: "Ошибка загрузки данных"
                    )

                }
        }
    }
}