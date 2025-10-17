package net.worksation.core.features.landing.data.repository.local

import net.worksation.core.features.landing.domain.model.Token

internal interface ILandingLocalDS {
    suspend fun saveLoginResponse(model: Token)
}