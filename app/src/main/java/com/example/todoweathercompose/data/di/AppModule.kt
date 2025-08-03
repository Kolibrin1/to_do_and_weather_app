package com.example.todoweathercompose.data.di

import android.content.Context
import androidx.room.Room
import com.example.todoweathercompose.data.local.AppDatabase
import com.example.todoweathercompose.data.local.LocalWeatherDataSource
import com.example.todoweathercompose.data.local.NoteDao
import com.example.todoweathercompose.data.local.WeatherDao
import com.example.todoweathercompose.data.remote.RemoteWeatherDataSource
import com.example.todoweathercompose.data.remote.WeatherApi
import com.example.todoweathercompose.data.repository.NoteRepositoryImpl
import com.example.todoweathercompose.data.repository.WeatherRepositoryImpl
import com.example.todoweathercompose.domain.repository.NoteRepository
import com.example.todoweathercompose.domain.repository.WeatherRepository
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideNoteDao(db: AppDatabase): NoteDao = db.noteDao()

    @Provides
    @Singleton
    fun provideWeatherDao(db: AppDatabase): WeatherDao = db.weatherDao()

    @Provides
    @Singleton
    fun provideNoteRepository(dao: NoteDao): NoteRepository = NoteRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideGson(): Gson = Gson()

    @Provides
    @Singleton
    fun provideWeatherApi(client: OkHttpClient, gson: Gson): WeatherApi {
        return Retrofit.Builder()
            .baseUrl("https://wttr.in/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(WeatherApi::class.java)
    }

    @Provides
    @Singleton
    fun provideLocalWeatherDataSource(dao: WeatherDao): LocalWeatherDataSource = LocalWeatherDataSource(dao)

    @Provides
    @Singleton
    fun provideRemoteWeatherDataSource(api: WeatherApi): RemoteWeatherDataSource = RemoteWeatherDataSource(api)

    @Provides
    @Singleton
    fun provideWeatherRepository(
        local: LocalWeatherDataSource,
        remote: RemoteWeatherDataSource
    ): WeatherRepository = WeatherRepositoryImpl(local, remote)
}