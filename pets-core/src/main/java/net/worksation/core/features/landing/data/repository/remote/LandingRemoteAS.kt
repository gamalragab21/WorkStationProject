package net.worksation.core.features.landing.data.repository.remote

import net.worksation.core.common.domain.model.request.RemoteRequest
import net.worksation.core.common.domain.repository.remote.INetworkProvider
import net.worksation.core.features.landing.data.model.TokenDto
import net.worksation.core.features.landing.data.repository.remote.ILandingRemoteAS

internal class LandingRemoteAS(
    private val provider: INetworkProvider
) : ILandingRemoteAS {

    override suspend fun login(remoteRequest: RemoteRequest): TokenDto {
        return provider.postFormData(
            responseWrappedModel = TokenDto::class.java, pathUrl = TOKEN_PATH,
            headers = remoteRequest.requestHeaders,
            requestBody = remoteRequest.requestBody
        )
    }

    companion object {
        private const val TOKEN_PATH = "v2/oauth2/token"
    }
}