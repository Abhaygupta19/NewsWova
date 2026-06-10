package com.techiguru.newswave.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class NewsTypeConverters {
    @TypeConverter
    fun fromCategoryList(value: List<String>?): String? {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toCategoryList(value: String?): List<String>? {
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(value, listType)
    }
}
