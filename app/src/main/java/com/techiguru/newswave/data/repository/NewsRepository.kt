package com.techiguru.newswave.data.repository

import com.techiguru.newswave.data.model.Article
import com.techiguru.newswave.data.model.NewsResponse
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getTopHeadlines(category: String?, country: String? = null, page: Int): NewsResponse
    suspend fun searchNews(query: String, page: Int): NewsResponse
    suspend fun upsert(article: Article)
    suspend fun deleteArticle(article: Article)
    fun getSavedNews(): Flow<List<Article>>
}
