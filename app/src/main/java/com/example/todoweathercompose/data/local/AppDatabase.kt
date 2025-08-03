package com.example.todoweathercompose.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.todoweathercompose.data.local.entity.WeatherCache
import com.example.todoweathercompose.domain.model.Note

@Database(
    entities = [Note::class, WeatherCache::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao
    abstract fun weatherDao(): WeatherDao
}