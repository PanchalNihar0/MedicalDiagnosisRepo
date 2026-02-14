package com.mediscreen.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mediscreen.data.model.Disease
import com.mediscreen.ui.screens.AboutScreen
import com.mediscreen.ui.screens.HomeScreen
import com.mediscreen.ui.screens.PredictorScreen

/**
 * Navigation routes for the app.
 */
object Routes {
    const val HOME = "home"
    const val ABOUT = "about"
    const val PREDICTOR = "predictor/{diseaseId}"
    
    fun predictor(diseaseId: String) = "predictor/$diseaseId"
}

/**
 * Main navigation host for the app.
 */
@Composable
fun MediScreenNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onDiseaseClick = { disease ->
                    navController.navigate(Routes.predictor(disease.id))
                },
                onAboutClick = {
                    navController.navigate(Routes.ABOUT)
                }
            )
        }
        
        composable(Routes.ABOUT) {
            AboutScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Routes.PREDICTOR,
            arguments = listOf(
                navArgument("diseaseId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val diseaseId = backStackEntry.arguments?.getString("diseaseId") ?: return@composable
            val disease = Disease.fromId(diseaseId) ?: return@composable
            
            PredictorScreen(
                disease = disease,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
