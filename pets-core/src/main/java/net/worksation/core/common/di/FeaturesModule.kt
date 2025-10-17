package net.worksation.core.common.di

import net.worksation.core.features.landing.di.landingDIModule
import org.koin.dsl.module

val featuresModule = module {
    includes(landingDIModule)
}