package com.techiguru.newswave.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.techiguru.newswave.data.model.Article

@Database(entities = [Article::class], version = 1)
@TypeConverters(NewsTypeConverters::class)
abstract class NewsDatabase : RoomDatabase() {
    abstract val newsDao: NewsDao
}
