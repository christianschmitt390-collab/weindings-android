package com.example.weindings.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

@JsonClass(generateAdapter = true)
data class WineDto(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "winery") val winery: String,
    @Json(name = "vintage") val vintage: Int?,
    @Json(name = "price") val price: Double?,
    @Json(name = "grape_variety") val grapeVariety: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "image_url") val imageUrl: String?,
    @Json(name = "category") val category: String?
)

interface WineApi {

    @GET("wines")
    suspend fun getWines(): Response<List<WineDto>>

    @GET("wines/{id}")
    suspend fun getWine(@Path("id") id: String): Response<WineDto>
}
