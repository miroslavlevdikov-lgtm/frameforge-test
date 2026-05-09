package com.frameforge.test.di

import androidx.room.Room
import com.frameforge.test.data.database.FrameForgeTestFRFGSPRBTDatabase
import org.koin.dsl.module

private const val DB_NAME = "sprbt_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = FrameForgeTestFRFGSPRBTDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<FrameForgeTestFRFGSPRBTDatabase>().bookingDao()}

}