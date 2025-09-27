package com.example.testpockemonapp.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.testpockemonapp.ui.screens.DetailsScreen
import com.example.testpockemonapp.ui.screens.MainScreen
import com.example.testpockemonapp.viewmodel.MainViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun MyNavigationHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController, startDestination = Routes.Main.path
    ) {
        composable(Routes.Main.path) { parent ->
            val parentEntry = remember(parent) {
                navController.getBackStackEntry(navController.graph.id)
            }
            val vm = hiltViewModel<MainViewModel>(parentEntry)
            MainScreen(
                mainViewModel = vm,
                navController = navController
            )
        }

        composable(Routes.Details.path) { parent ->
            val parentEntry = remember(parent) {
                navController.getBackStackEntry(navController.graph.id)
            }
            val vm = hiltViewModel<MainViewModel>(parentEntry)
            DetailsScreen(
                mainViewModel = vm,
                navController = navController
            )
        }
    }
}