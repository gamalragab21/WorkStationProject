package net.workSation.workstationexampleapp.app.screens.landing.presentation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import net.workSation.workstationexampleapp.app.navigation.AppScreen
import net.workSation.workstationexampleapp.app.navigation.ScreenProviders
import net.workSation.workstationexampleapp.extentions.collectSingleEvent
import net.workSation.workstationexampleapp.extentions.getViewModel

object LandingScreen : AppScreen {
    override val route = "landingScreen"

    override fun register(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
        providers: ScreenProviders
    ) {
        navGraphBuilder.composable(route) {
            val viewModel = getViewModel<LandingViewModel>()
            val state = viewModel.viewState.collectAsState().value

            viewModel.singleEvent.collectSingleEvent { event ->
                when (event) {
                    LandingEvent.NavigateToHome -> navController.navigate("")
                }
            }

            providers.splashScreen.Content(state) { action ->
                viewModel.processIntent(action)
            }
        }
    }
}