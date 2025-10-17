package net.workSation.workstationexampleapp.app.screens.landing.presentation

import android.util.Log
import androidx.lifecycle.viewModelScope
import net.workSation.workstationexampleapp.app.mvi.PetsViewModel
import net.worksation.core.common.data.model.Resource
import net.worksation.core.features.landing.domain.interactor.GenerateTokenUC
import net.worksation.core.features.landing.domain.model.TokenRequest

internal class LandingViewModel(
    private val generateTokenUC: GenerateTokenUC
) : PetsViewModel<LandingAction, LandingEvent, LandingState>(LandingState()) {

    private fun generateToken() {
        generateTokenUC.invoke(
            viewModelScope, TokenRequest(
                apiKey = "wI6RfGYCgQcH6nThsUB4ztwvODMibQa4p3cKnArKEBUVpitwvO",
                "oHqvx4CSkkxWpz717FZRBIrO1SYcsUA9b0WzbOqy"
            )
        ) {
            when (it) {
                is Resource.Failure -> {
                    updateState { copy(error = it.exception) }
                    updateState { copy(isLoading = false) }
                }
                is Resource.Progress -> updateState { copy(isLoading = it.loading) }
                is Resource.Success -> {
                    updateState { copy(isLoading = false) }
                    Log.e("GAMALRAGAB", "initMPOCSdk: ${it.model}")
                }
            }
        }
        updateState { copy(isLoading = false )}
    }




    override fun onActionTrigger(action: LandingAction) {
        updateState { copy(error = null) }
        when (action) {
            LandingAction.CheckUserStatus -> {
                generateToken()
            }
        }
    }
}