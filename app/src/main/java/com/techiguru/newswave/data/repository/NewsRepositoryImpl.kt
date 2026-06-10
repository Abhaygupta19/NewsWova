package com.techiguru.newswave.data.repository

import com.techiguru.newswave.data.api.NewsApi
import com.techiguru.newswave.data.local.NewsDao
import com.techiguru.newswave.data.model.Article
import com.techiguru.newswave.data.model.NewsResponse
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApi,
    private val dao: NewsDao
) : NewsRepository {
    override suspend fun getTopHeadlines(category: String?, country: String?, page: Int): NewsResponse {
        return api.getLatestNews(category = category, country = country)
    }

    override suspend fun searchNews(query: String, page: Int): NewsResponse {
        return api.searchNews(query = query)
    }

    override suspend fun upsert(article: Article) {
        dao.upsert(article)
    }

    override suspend fun deleteArticle(article: Article) {
        dao.deleteArticle(article)
    }

    override fun getSavedNews(): Flow<List<Article>> {
        return dao.getBookmarkedArticles()
    }
}
