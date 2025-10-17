package net.worksation.core.app

import net.worksation.core.common.di.petsCoreDiModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(petsCoreDiModule)
    }
}