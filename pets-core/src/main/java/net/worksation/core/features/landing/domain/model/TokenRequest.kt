package net.worksation.core.features.landing.domain.model

import net.worksation.core.common.data.consts.Constants
import net.worksation.core.common.domain.model.request.IRequestValidation
import net.worksation.core.common.domain.model.request.RemoteRequest
import net.worksation.core.common.domain.model.request.RequestContractType


data class TokenRequest(
    var apiKey: String,
    var secretKey: String,
    var grantType: String = "client_credentials"
) : IRequestValidation {

    override val remoteMap: RemoteRequest
        get() = RemoteRequest(
            requestBody = hashMapOf(
                Constants.API_KEY to apiKey,
                Constants.SECRET_KEY to secretKey,
                Constants.GRANT_TYPE to grantType
            )
        )

    override fun isInitialState(): Boolean =
        apiKey.isEmpty() || secretKey.isEmpty()

    override fun getRequestContracts(): HashMap<RequestContractType, HashMap<String, Boolean>> {
        return hashMapOf(
            RequestContractType.BODY to hashMapOf(
                Constants.API_KEY to true,
                Constants.SECRET_KEY to true,
                Constants.GRANT_TYPE to false,
            ),
            RequestContractType.QUERIES to hashMapOf(
                Constants.API_KEY to true,
                Constants.SECRET_KEY to true,
                Constants.GRANT_TYPE to false,
            )
        )
    }
}