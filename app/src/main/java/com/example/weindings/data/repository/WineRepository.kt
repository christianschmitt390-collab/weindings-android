package com.example.weindings.data.repository

import com.example.weindings.BuildConfig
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
                if (BuildConfig.DEBUG) WineResult.Success(mockWines())
                else WineResult.Error("Fehler beim Laden der Weine")
            }
        } catch (e: Exception) {
            if (BuildConfig.DEBUG) WineResult.Success(mockWines())
            else WineResult.Error(e.message ?: "Ein unbekannter Fehler ist aufgetreten")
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

    private fun mockWines(): List<Wine> = listOf(
        Wine(
            id = "1",
            name = "Riesling Classic",
            winery = "Weingut Müller",
            vintage = 2022,
            price = 12.90,
            grapeVariety = "Riesling",
            description = "Frischer, mineralischer Riesling mit feiner Säure und Zitrusaromen.",
            imageUrl = null,
            category = "Weißwein"
        ),
        Wine(
            id = "2",
            name = "Spätburgunder Reserve",
            winery = "Burgunderhof",
            vintage = 2020,
            price = 18.50,
            grapeVariety = "Spätburgunder",
            description = "Eleganter Rotwein mit Aromen von Kirsche, Vanille und feinen Gewürzen.",
            imageUrl = null,
            category = "Rotwein"
        ),
        Wine(
            id = "3",
            name = "Rosé de Provence",
            winery = "Domaine Saint-Hilaire",
            vintage = 2023,
            price = 9.90,
            grapeVariety = "Grenache, Cinsault",
            description = "Leichter, fruchtiger Rosé mit Noten von Erdbeere und Pfirsich.",
            imageUrl = null,
            category = "Rosé"
        ),
        Wine(
            id = "4",
            name = "Chardonnay Barrique",
            winery = "Weingut Sonnenhof",
            vintage = 2021,
            price = 15.90,
            grapeVariety = "Chardonnay",
            description = "Vollmundiger Weißwein mit Butternoten und feiner Holzaromatik.",
            imageUrl = null,
            category = "Weißwein"
        ),
        Wine(
            id = "5",
            name = "Cabernet Sauvignon",
            winery = "Maison Rouge",
            vintage = 2019,
            price = 22.00,
            grapeVariety = "Cabernet Sauvignon",
            description = "Kraftvoller Rotwein mit dunklen Beeren, Tabak und sanften Tanninen.",
            imageUrl = null,
            category = "Rotwein"
        ),
        Wine(
            id = "6",
            name = "Grauburgunder Trocken",
            winery = "Weingut am Berg",
            vintage = 2022,
            price = 11.50,
            grapeVariety = "Grauburgunder",
            description = "Trockener Grauburgunder mit Nussaromen und einer knackigen Säure.",
            imageUrl = null,
            category = "Weißwein"
        )
    )
}
