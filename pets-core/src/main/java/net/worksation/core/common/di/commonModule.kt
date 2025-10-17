package net.worksation.core.common.di

import net.worksation.core.common.data.error.GeneralErrorHandlerImpl
import net.worksation.core.common.domain.error.ErrorHandler
import org.koin.dsl.module


internal val petsCoreDiModule = module {
    includes(networkModule)
    includes(kVaultModule)
    includes(featuresModule)
    single<ErrorHandler> { GeneralErrorHandlerImpl() }
}