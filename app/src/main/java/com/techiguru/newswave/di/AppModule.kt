package com.techiguru.newswave.di

import android.content.Context
import androidx.room.Room
import com.techiguru.newswave.data.api.NewsApi
import com.techiguru.newswave.data.local.NewsDao
import com.techiguru.newswave.data.local.NewsDatabase
import com.techiguru.newswave.data.repository.NewsRepository
import com.techiguru.newswave.data.repository.NewsRepositoryImpl
import com.techiguru.newswave.util.SessionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideNewsApi(): NewsApi {
        return Retrofit.Builder()
            .baseUrl(NewsApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNewsDatabase(@ApplicationContext context: Context): NewsDatabase {
        return Room.databaseBuilder(
            context,
            NewsDatabase::class.java,
            "news_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideNewsDao(db: NewsDatabase): NewsDao = db.newsDao

    @Provides
    @Singleton
    fun provideNewsRepository(api: NewsApi, dao: NewsDao): NewsRepository {
        return NewsRepositoryImpl(api, dao)
    }

    @Provides
    @Singleton
    fun provideSessionManager(@ApplicationContext context: Context): SessionManager {
        return SessionManager(context)
    }
}
