package net.worksation.core.features.landing.domain.repository

import net.worksation.core.common.domain.model.request.RemoteRequest
import net.worksation.core.features.landing.domain.model.Token

interface ILandingRepo {
    suspend fun generateToken(remoteMap: RemoteRequest): Token
    suspend fun saveLoginResponse(token: Token)
}