package net.workSation.workstationexampleapp.app.navigation

import androidx.compose.runtime.Composable
import net.workSation.workstationexampleapp.app.screens.landing.presentation.LandingAction
import net.workSation.workstationexampleapp.app.screens.landing.presentation.LandingState
import net.workSation.workstationexampleapp.ui.views.SplashScreen

fun interface ComposableScreen<S, A> {
    @Composable
    fun Content(state: S, triggerAction: (A) -> Unit)
}

object ScreenProviders {
    val splashScreen: ComposableScreen<LandingState, LandingAction> =
        ComposableScreen { s, a -> SplashScreen(s, a) }
}