package com.example.artgallery.presenter.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.network.NetworkHeaders
import coil3.network.httpHeaders
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.artgallery.R
import com.example.artgallery.domain.ArtWork
import com.example.artgallery.ui.theme.OrangeGradientStart
import com.example.artgallery.ui.theme.PrimaryOrangeGradient
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtDetailContent(artwork: ArtWork, onBack: () -> Unit) {

    val headers = NetworkHeaders.Builder()
        .set("User-Agent", "ArtGalleryApp/1.0 (student@example.com)")
        .set("AIC-User-Agent", "ArtGalleryApp (student@example.com)")
        .build()

    val scaffoldState = rememberBottomSheetScaffoldState()
    val scope = rememberCoroutineScope()

    val scrollState = rememberScrollState()
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetPeekHeight = 110.dp,
        sheetDragHandle = null,
        sheetShadowElevation = 0.dp,
        sheetContainerColor = Color.Transparent,
        sheetShape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
        sheetContent = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 500.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .padding(top = 24.dp)
                        .background(
                            Color.White,
                            RoundedCornerShape(topStart = 70.dp, topEnd = 70.dp)
                        )
                        .padding(top = 40.dp, start = 24.dp, end = 24.dp, bottom = 10.dp)
                        .navigationBarsPadding()
                        .verticalScroll(scrollState),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.edit),
                            contentDescription = null,
                            tint = OrangeGradientStart
                        )
                        Text(
                            text = "Digital Illustration",
                            color = colorResource(id = R.color.dark_title)
                        )
                    }
                    InfoItem(artwork)
                }
                val currentValue = scaffoldState.bottomSheetState.currentValue
                Button(
                    onClick = {
                        scope.launch {
                            if (currentValue == SheetValue.Expanded) {
                                scaffoldState.bottomSheetState.partialExpand()
                            } else {
                                scaffoldState.bottomSheetState.expand()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues()
                ) {
                    Box(
                        modifier = Modifier
                            .background(PrimaryOrangeGradient, RoundedCornerShape(12.dp))
                            .padding(horizontal = 40.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Overview"
                        )
                    }
                }
            }
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 15.dp)
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(artwork.imageUrl)
                    .httpHeaders(headers)
                    .crossfade(true)
                    .build(),
                contentDescription = artwork.title,
                contentScale = ContentScale.Crop,
                onError = { error ->
                    Log.e(
                        "COIL_ERROR",
                        "Причина: ${error.result.throwable}"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 160.dp)
                    .fillMaxSize()
            )
            Icon(
                painter = painterResource(id = R.drawable.back),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .clickable {
                        onBack()
                    }
                    .statusBarsPadding()
                    .align(Alignment.TopStart)
            )
        }
    }
}