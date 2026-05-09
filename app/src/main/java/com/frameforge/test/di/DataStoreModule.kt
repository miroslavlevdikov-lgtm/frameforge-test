package com.frameforge.test.di

import com.frameforge.test.data.datastore.SPRBTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SPRBTOnboardingPrefs(androidContext()) }
}