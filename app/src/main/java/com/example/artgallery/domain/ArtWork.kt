package com.example.artgallery.domain

import com.example.artgallery.data.PictureResponse

data class ArtWork(
    val id: Int,
    val title: String?,
    val artist: String?,
    val years: String,
    val imageUrl: String?,
    val medium: String?,
    val description: String?,
    val shortDescription: String?,
    val place: String?
)

fun PictureResponse.toDomain(iiiUrl: String): ArtWork {
    return ArtWork(
        id = id,
        title = title ?: "Untitled",
        artist = artist ?: "Unknown artist",
        years = "$dateStart - $dateEnd",
        imageUrl = imageId?.let { "$iiiUrl/$it/full/843,/0/default.jpg" },
        medium = mediumDisplay ?: "Unknown medium",
        description = (description ?: shortDescription ?: "No description")
            .replace(Regex("<.*?>"), ""),
        shortDescription = (shortDescription ?: "No description")
            .replace(Regex("<.*?>"), ""),
        place = place ?: "Unknown location"
    )
}