package net.worksation.core.features.landing.domain.interactor

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import net.worksation.core.common.domain.interactor.BaseUseCase
import net.worksation.core.features.landing.domain.model.Token
import net.worksation.core.features.landing.domain.model.TokenRequest
import net.worksation.core.features.landing.domain.repository.ILandingRepo

class GenerateTokenUC(private val repo: ILandingRepo) : BaseUseCase<Token, TokenRequest>() {

    override fun executeDS(body: TokenRequest?): Flow<Token> = flow {
        requireBody(body).validateRequestContract()
        val token = repo.generateToken(body!!.remoteMap)
        saveTokenResponse(token)
        emit(token)
    }

    private suspend fun saveTokenResponse(token: Token) {
        repo.saveLoginResponse(token)
    }
}