package net.workSation.workstationexampleapp.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import net.workSation.workstationexampleapp.app.screens.landing.presentation.LandingScreen


@Composable
fun PetFinderApp() {
    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = LandingScreen.route
    ) {
        ScreenRegistry.mainAppScreens.forEach { screen ->
            screen.register(this, navController, ScreenProviders)
        }
//        composable("splash") {
//            SplashScreen(navController)
//        }
//        composable("home") {
//            HomeScreen(navController)
//        }
//        composable(
//            route = "animalList/{type}",
//            arguments = listOf(navArgument("type") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val type = backStackEntry.arguments?.getString("type") ?: "All"
//            AnimalListScreen(navController, type)
//        }
//        composable(
//            route = "animalDetail/{animalId}",
//            arguments = listOf(navArgument("animalId") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val animalId = backStackEntry.arguments?.getString("animalId") ?: ""
//            AnimalDetailScreen(navController, animalId)
//        }
    }
}