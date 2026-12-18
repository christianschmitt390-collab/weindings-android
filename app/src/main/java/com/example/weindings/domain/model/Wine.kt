package com.example.weindings.domain.model

data class Wine(
    val id: String,
    val name: String,
    val winery: String,
    val vintage: Int?,
    val price: Double?,
    val grapeVariety: String?,
    val description: String?,
    val imageUrl: String?,
    val category: String?
)
