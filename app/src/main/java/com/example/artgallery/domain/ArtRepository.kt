package com.example.artgallery.domain

import android.util.Log
import com.example.artgallery.data.ArtApiService
import com.example.artgallery.data.ArtRetrofitClient

class ArtRepository(
    private val api: ArtApiService = ArtRetrofitClient.api
) {
    suspend fun getArtPictures(page: Int): Result<ArtPage> {
        return runCatching {
            val response = api.getAllPicture(page = page)
            val iiiUrl = response.config?.iiifUrl ?: "https://www.artic.edu/iiif/2"
            val list = response.data.map { it.toDomain(iiiUrl) }
            val withImages = list.filter { it.imageUrl != null }
            Log.d(
                "ART_DEBUG",
                "С фото: ${withImages.size} из ${list.size}. Пример URL: ${withImages.firstOrNull()?.imageUrl}"
            )
            val pagination = response.pagination
            val hasMore = if (pagination == null) {
                false
            } else {
                pagination.currentPage < pagination.totalPages
            }
            ArtPage(withImages, hasMore)

        }
    }

    suspend fun getArtPictureById(id: Int): Result<ArtWork> {
        return runCatching {
            val response = api.getOnePicture(id)
            val iiiUrl = response.config?.iiifUrl ?: "https://www.artic.edu/iiif/2"
            response.data.toDomain(iiiUrl)
        }
    }
}