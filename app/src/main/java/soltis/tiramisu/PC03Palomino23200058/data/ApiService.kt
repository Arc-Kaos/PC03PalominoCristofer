package soltis.tiramisu.PC03Palomino23200058.data

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("fetch-all")
    suspend fun getExchangeRates(
        @Query("from") from: String,
        @Query("api_key") apiKey: String = "703c62db48-8c9e5429eb-thnq0l"
    ): ExchangeRateResponse
}
