package com.frameforge.test.di

import com.frameforge.test.data.repository.FrameForgeTestRepository
import com.frameforge.test.data.repository.SPRBTOnboardingRepo
import com.frameforge.test.data.repository.FrameForgeTestFRFGServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SPRBTOnboardingRepo(
            sprbtOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { FrameForgeTestFRFGServiceRepository() }

    single{
        FrameForgeTestRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}