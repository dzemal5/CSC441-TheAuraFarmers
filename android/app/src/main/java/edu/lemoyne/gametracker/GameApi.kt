

package edu.lemoyne.gametracker

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface GameApi {

    @GET("rest/v1/showcase_items")
    suspend fun getGames(
        @Header("apikey") apiKey: String,
        @Header("Authorization") authorization: String,
        @Query("select") select: String = "*"
    ): List<Game>

    @GET("rest/v1/showcase_items")
    suspend fun getGameById(
        @Header("apikey") apiKey: String,
        @Header("Authorization") authorization: String,
        @Query("id") id: String,
        @Query("select") select: String = "*"
    ): List<Game>
}