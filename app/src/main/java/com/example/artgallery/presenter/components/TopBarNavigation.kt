package com.example.artgallery.presenter.components

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.artgallery.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarNavigation(
    navigateBack: () -> Unit,
    title: String
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title
            )
        },
        navigationIcon = {
            IconButton(onClick = navigateBack) {
                Icon(
                    painterResource(id = R.drawable.back),
                    contentDescription = null
                )
            }
        }
    )
}
