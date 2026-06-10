package com.techiguru.newswave.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class Article(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val article_id: String? = null,
    val title: String? = null,
    val link: String? = null,
    val description: String? = null,
    val content: String? = null,
    val pubDate: String? = null,
    val image_url: String? = null,
    val source_id: String? = null,
    val category: List<String>? = null,
    val isBookmarked: Boolean = false
)
