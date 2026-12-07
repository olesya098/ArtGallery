package com.example.artgallery.domain

data class ArtPage (
    val artworks: List<ArtWork>,
    val hasMore: Boolean
)