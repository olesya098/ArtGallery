package com.example.artgallery.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ArtApiService {

    @GET("api/v1/artworks")
    suspend fun getAllPicture(
        @Query("page") page: Int,
        @Query("limit") limit: Int = 20,
    ): ArtworksListResponse

    @GET("api/v1/artworks/{id}")
    suspend fun getOnePicture(@Path("id") id: Int): SingleArtworkResponse
}