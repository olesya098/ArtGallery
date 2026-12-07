package com.example.artgallery.navigate

import kotlinx.serialization.Serializable

//Граф навигации — карта всех экранов (пунктов назначения / destinations) и связей между ними.
@Serializable
object ArtPictureUI

@Serializable
data class ArtPictureDescription(val pictureId: Int)
