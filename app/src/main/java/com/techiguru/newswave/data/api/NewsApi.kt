package com.techiguru.newswave.data.api

import com.techiguru.newswave.data.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("api/1/latest")
    suspend fun getLatestNews(
        @Query("apikey") apiKey: String = API_KEY,
        @Query("category") category: String? = null,
        @Query("country") country: String? = null,
        @Query("language") language: String = "en"
    ): NewsResponse

    @GET("api/1/news")
    suspend fun searchNews(
        @Query("apikey") apiKey: String = API_KEY,
        @Query("q") query: String,
        @Query("language") language: String = "en"
    ): NewsResponse

    companion object {
        const val API_KEY = "pub_19b1db7a97bc40f1ac7f4415bc18d6ba"
        const val BASE_URL = "https://newsdata.io/"
    }
}
