package net.worksation.core.features.landing.data.model

import com.google.gson.annotations.SerializedName
import net.worksation.core.common.data.model.dto.BaseDto
// token expiry message code
internal data class TokenDto(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("expires_in")
    val expiresIn: Int
) : BaseDto()