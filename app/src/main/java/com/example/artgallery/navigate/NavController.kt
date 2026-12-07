package com.example.artgallery.navigate

import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.artgallery.presenter.ArtPictureDescription
import com.example.artgallery.presenter.ArtPictureUI

@Composable
fun AppNavigation() {
    //Контроллер навигации
    val navController = rememberNavController()

    //хост - элемент интерфейса содержащий текущий пункт назначения
    NavHost(
        navController = navController,
        startDestination = ArtPictureUI
    ) {
        composable<ArtPictureUI> {
            ArtPictureUI(
                onArtClick = { id ->
                    //Контроллер навигации
                    navController.navigate(ArtPictureDescription(pictureId = id))
                },
            )
        }
        composable<ArtPictureDescription> {
            val route = it.toRoute<ArtPictureDescription>()
            ArtPictureDescription(
                pictureId = route.pictureId,
                //Контроллер навигации
                onBack = { navController.popBackStack() }
            )

        }
    }
}