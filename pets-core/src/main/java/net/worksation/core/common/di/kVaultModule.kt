package net.worksation.core.common.di

import net.worksation.core.common.data.repository.local.keyValue.StorageKeyValueFile
import net.worksation.core.common.domain.repository.local.keyValue.IStorageKeyValue
import net.worksation.core.common.domain.repository.local.keyValue.IStorageKeyValueFile
import org.koin.dsl.module

val kVaultModule = module {

    single<IStorageKeyValueFile> { StorageKeyValueFile(get()) }

    single<IStorageKeyValue> {
        get<IStorageKeyValueFile>(IStorageKeyValueFile::class).storageKV
    }
}
