package com.frameforge.test.di

import com.frameforge.test.ui.viewmodel.FrameForgeTestViewModel
import com.frameforge.test.ui.viewmodel.FrameForgeTestFRFGCheckoutViewModel
import com.frameforge.test.ui.viewmodel.SPRBTOnboardingVM
import com.frameforge.test.ui.viewmodel.FrameForgeTestFRFGServiceDetailsViewModel
import com.frameforge.test.ui.viewmodel.FrameForgeTestFRFGServiceViewModel
import com.frameforge.test.ui.viewmodel.SPRBTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        SPRBTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SPRBTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        FrameForgeTestFRFGServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        FrameForgeTestFRFGServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        FrameForgeTestViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        FrameForgeTestFRFGCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}