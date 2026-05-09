package com.frameforge.test.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.frameforge.test.data.dao.BookingDao
import com.frameforge.test.data.database.converter.Converters
import com.frameforge.test.data.entity.FrameForgeTestEntity

@Database(
    entities = [FrameForgeTestEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FrameForgeTestFRFGSPRBTDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

