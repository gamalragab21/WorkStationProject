package net.worksation.core.features.landing.domain.model

import net.worksation.core.common.domain.model.BaseDomain

data class Token(
    val accessToken: String, val expiresIn: Int
) : BaseDomain()