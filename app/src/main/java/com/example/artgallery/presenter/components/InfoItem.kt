package com.example.artgallery.presenter.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.artgallery.R
import com.example.artgallery.domain.ArtWork
import com.example.artgallery.ui.theme.LiteTitle

@Composable
fun InfoItem(artwork: ArtWork) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 24.dp),
    ) {
        Text(
            text = "Artist",
            color = LiteTitle
        )
        Text(
            text = artwork.artist.toString(),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Size",
            color = LiteTitle,
            modifier = Modifier.padding(top = 5.dp)
        )
        Text(
            text = artwork.medium.toString(),
            fontWeight = FontWeight.Bold

        )
        Text(
            text = "Location",
            color = LiteTitle,
            modifier = Modifier.padding(top = 5.dp)
        )
        Text(
            text = artwork.place.toString(),
            fontWeight = FontWeight.Bold

        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            thickness = 1.dp,
            color = LiteTitle
        )

        Text(
            text = artwork.shortDescription.toString(),
            modifier = Modifier.padding(bottom = 10.dp)
        )
    }
}