package com.frameforge.test.data.model

import java.time.LocalTime

data class ServiceModel(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val durationMinutes: Int = 90,
    val features: List<String> = emptyList(),
    val imageUrl: String,
)
