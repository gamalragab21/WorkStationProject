package net.worksation.core.features.landing.data.repository.local

import net.worksation.core.android.extentions.toJson
import net.worksation.core.common.data.repository.local.keyValue.StorageKeyEnum
import net.worksation.core.common.domain.repository.local.keyValue.IStorageKeyValueFile
import net.worksation.core.features.landing.domain.model.Token
import net.worksation.core.features.landing.data.repository.local.ILandingLocalDS

internal class LandingLocalDS(private val storage: IStorageKeyValueFile) : ILandingLocalDS {

    override suspend fun saveLoginResponse(model: Token) {
        val userToken = model.toJson()
        storage.storageKV.saveEntry(StorageKeyEnum.ACTIVATE_TOKEN, userToken)
    }
}