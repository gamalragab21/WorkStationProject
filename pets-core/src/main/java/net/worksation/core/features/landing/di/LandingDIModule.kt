package net.worksation.core.features.landing.di

import net.worksation.core.features.landing.data.repository.LandingRepoImp
import net.worksation.core.features.landing.data.repository.local.LandingLocalDS
import net.worksation.core.features.landing.data.repository.remote.LandingRemoteAS
import net.worksation.core.features.landing.domain.interactor.GenerateTokenUC
import net.worksation.core.features.landing.domain.repository.ILandingRepo
import net.worksation.core.features.landing.data.repository.local.ILandingLocalDS
import net.worksation.core.features.landing.data.repository.remote.ILandingRemoteAS
import org.koin.dsl.module

val landingDIModule = module {
    single { GenerateTokenUC(get()) }
    single<ILandingRepo> { LandingRepoImp(get(), get()) }

    single<ILandingLocalDS> { LandingLocalDS(get()) }
    single<ILandingRemoteAS> { LandingRemoteAS(get()) }
}