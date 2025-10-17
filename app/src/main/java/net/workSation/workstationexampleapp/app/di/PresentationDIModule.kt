package net.workSation.workstationexampleapp.app.di

import net.workSation.workstationexampleapp.BuildConfig
import net.workSation.workstationexampleapp.app.screens.landing.presentation.LandingViewModel
import org.koin.dsl.module


val presentationDIModule = module {
    single {
        BuildConfig
        LandingViewModel(get()) }
}