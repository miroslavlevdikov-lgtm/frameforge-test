package com.frameforge.test.data.repository

import com.frameforge.test.data.dao.BookingDao
import com.frameforge.test.data.entity.FrameForgeTestEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class FrameForgeTestRepository(
    private val bookingDao: BookingDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {
    fun observeAll(): Flow<List<FrameForgeTestEntity>> {
        return bookingDao.observeAll()
    }

    suspend fun save(bookingEntity: FrameForgeTestEntity) {
        return withContext(coroutineDispatcher) {
            bookingDao.save(bookingEntity)
        }
    }

    suspend fun deleteByBookingNumber(bookingNumber: String) {
        withContext(coroutineDispatcher) {
            bookingDao.deleteByBookingNumber(bookingNumber)
        }
    }
}