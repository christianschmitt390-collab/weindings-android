package com.example.weindings.data.repository

import com.example.weindings.data.remote.WineApi
import com.example.weindings.data.remote.WineDto
import com.example.weindings.domain.model.Wine
import javax.inject.Inject
import javax.inject.Singleton

sealed class WineResult<out T> {
    data class Success<T>(val data: T) : WineResult<T>()
    data class Error(val message: String) : WineResult<Nothing>()
}

@Singleton
class WineRepository @Inject constructor(
    private val wineApi: WineApi
) {

    suspend fun getWines(): WineResult<List<Wine>> {
        return try {
            val response = wineApi.getWines()
            if (response.isSuccessful) {
                val wines = response.body()?.map { it.toWine() }.orEmpty()
                WineResult.Success(wines)
            } else {
                WineResult.Error("Fehler beim Laden der Weine")
            }
        } catch (e: Exception) {
            WineResult.Error(e.message ?: "Ein unbekannter Fehler ist aufgetreten")
        }
    }

    private fun WineDto.toWine(): Wine = Wine(
        id = id,
        name = name,
        winery = winery,
        vintage = vintage,
        price = price,
        grapeVariety = grapeVariety,
        description = description,
        imageUrl = imageUrl,
        category = category
    )
}
