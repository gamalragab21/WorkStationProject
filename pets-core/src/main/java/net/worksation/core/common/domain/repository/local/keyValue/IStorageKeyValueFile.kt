package net.worksation.core.common.domain.repository.local.keyValue

interface IStorageKeyValueFile {
    val storageKV: IStorageKeyValue
    suspend fun clearStorageFile()
    suspend fun deleteStorageFile(): Boolean
}