package net.worksation.core.features.landing.data.mapper

import net.worksation.core.common.data.mapper.Mapper
import net.worksation.core.features.landing.data.model.TokenDto
import net.worksation.core.features.landing.domain.model.Token

internal object LandingMapper : Mapper<TokenDto, Token, Unit>() {

    override fun dtoToDomain(model: TokenDto): Token {
        return Token(model.accessToken, model.expiresIn).apply {
            model.mapBaseFields(this)
        }
    }
}