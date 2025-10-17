package net.workSation.workstationexampleapp.app.screens.landing.presentation

import net.workSation.workstationexampleapp.app.mvi.ViewAction
import net.workSation.workstationexampleapp.app.mvi.ViewEvent
import net.workSation.workstationexampleapp.app.mvi.ViewState
import net.worksation.core.common.data.model.exception.PetsException


sealed interface LandingAction : ViewAction{
    data object CheckUserStatus : LandingAction
}

internal sealed interface LandingEvent : ViewEvent {
    data object NavigateToHome : LandingEvent
}

data class LandingState(
    val isLoading: Boolean = false,
    val error: PetsException? = null
) : ViewState