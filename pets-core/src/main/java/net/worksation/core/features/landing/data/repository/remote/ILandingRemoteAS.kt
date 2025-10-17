package net.worksation.core.features.landing.data.repository.remote

import net.worksation.core.common.domain.model.request.RemoteRequest
import net.worksation.core.features.landing.data.model.TokenDto

internal interface ILandingRemoteAS {
    suspend fun login(remoteRequest: RemoteRequest): TokenDto
}