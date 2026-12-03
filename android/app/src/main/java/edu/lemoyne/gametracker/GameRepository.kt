package edu.lemoyne.gametracker

class GameRepository {

    private val api = RetrofitClient.api

    private val apiKey = "sb_publishable_rCWvnTdr8aKITsWo04tEiw_4Hu8DOJb"

    suspend fun getGames(): List<Game> {
        return api.getGames(
            apiKey,
            "Bearer $apiKey"
        )
    }

    suspend fun getGameById(id: Int): Game? {
        return api.getGameById(
            apiKey,
            "Bearer $apiKey",
            "eq.$id"
        ).firstOrNull()
    }
}