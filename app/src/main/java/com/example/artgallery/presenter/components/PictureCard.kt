package com.example.artgallery.presenter.components

import android.util.Log
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.network.NetworkHeaders
import coil3.network.httpHeaders
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.artgallery.domain.ArtWork

@Composable
fun PictureCard (
    artworks: ArtWork,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val headers = NetworkHeaders.Builder()
        .set("User-Agent", "ArtGalleryApp/1.0 (student@example.com)")
        .set("AIC-User-Agent", "ArtGalleryApp (student@example.com)")
        .build()

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ){
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(artworks.imageUrl)
                .httpHeaders(headers)
                .crossfade(true)
                .build(),
            contentDescription = artworks.title,
            contentScale = ContentScale.Crop,
            onError = { error ->
                Log.e("COIL_ERROR", "URL: ${artworks.imageUrl} | Причина: ${error.result.throwable}")
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 160.dp)
        )
    }
}