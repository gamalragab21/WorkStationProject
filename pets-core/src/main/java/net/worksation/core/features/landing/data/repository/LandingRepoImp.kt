package net.worksation.core.features.landing.data.repository

import net.worksation.core.common.domain.model.request.RemoteRequest
import net.worksation.core.features.landing.data.mapper.LandingMapper
import net.worksation.core.features.landing.domain.model.Token
import net.worksation.core.features.landing.domain.repository.ILandingRepo
import net.worksation.core.features.landing.data.repository.local.ILandingLocalDS
import net.worksation.core.features.landing.data.repository.remote.ILandingRemoteAS

internal class LandingRepoImp(
    private val remoteAS: ILandingRemoteAS,
    private val localDS: ILandingLocalDS
) : ILandingRepo {

    override suspend fun generateToken(remoteMap: RemoteRequest): Token {
        val result = remoteAS.login(remoteMap)
        return LandingMapper.dtoToDomain(result)
    }

    override suspend fun saveLoginResponse(token: Token) {
        localDS.saveLoginResponse(token)
    }
}