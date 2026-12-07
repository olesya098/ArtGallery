package com.example.artgallery.data
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArtworksListResponse(
    @SerialName("data")
    val data: List<PictureResponse> = emptyList(),
    @SerialName("config")
    val config: ConfigResponse? = null,
    @SerialName("pagination")
    val pagination: Pagination? = null
)
@Serializable
data class Pagination(
    @SerialName("current_page")
    val currentPage: Int,
    @SerialName("total_pages")
    val totalPages: Int
)
@Serializable
data class SingleArtworkResponse(
    @SerialName("data")
    val data: PictureResponse,
    @SerialName("config")
    val config: ConfigResponse? = null
)

@Serializable
data class ConfigResponse(
    @SerialName("iiif_url")
    val iiifUrl: String = "https://www.artic.edu/iiif/2"
)

@Serializable
data class PictureResponse(
    val id: Int,
    @SerialName("title")
    val title: String? = "Untitled",
    @SerialName("date_start")
    val dateStart: Int? = null,
    @SerialName("date_end")
    val dateEnd: Int? = null,
    @SerialName("artist_display")
    val artist: String? = null,
    @SerialName("place_of_origin")
    val place: String? = null,
    @SerialName("description")
    val description: String? = null,
    @SerialName("short_description")
    val shortDescription: String? = null,
    @SerialName("image_id")
    val imageId: String? = null,
    @SerialName("medium_display")
    val mediumDisplay: String? = null
)