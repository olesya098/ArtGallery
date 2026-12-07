package com.example.artgallery.presenter.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.artgallery.domain.ArtWork

@Composable
fun ArtGalleryGrid(
    artworks: List<ArtWork>,
    onArtClick: (Int) -> Unit,
    onLoadMore: () -> Unit
) {

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalItemSpacing = 12.dp,
        modifier = Modifier.fillMaxSize()
    ) {
        itemsIndexed(
            items = artworks,
            key = { index, artwork -> artwork.id },
        ) { index, artwork ->
            PictureCard(
                artworks = artwork,
                onClick = { onArtClick(artwork.id) }
            )
            LaunchedEffect(Unit) {
                if (index == artworks.size - 4){
                    onLoadMore()
                }
            }
        }
    }
}
