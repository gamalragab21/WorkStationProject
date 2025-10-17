package net.worksation.core.common.data.repository.local.keyValue

import net.worksation.core.common.domain.repository.local.keyValue.IStorageKeyEnum


internal enum class StorageKeyEnum(override val keyValue: String) : IStorageKeyEnum {
    ACTIVATE_TOKEN("activate_token"),
    UNDEFINED("");

    companion object {
        fun find(signature: String) = entries.find { it.keyValue == signature } ?: UNDEFINED
    }
}