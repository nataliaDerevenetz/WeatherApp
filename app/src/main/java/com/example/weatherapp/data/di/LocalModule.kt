package com.example.weatherapp.data.di

import android.content.Context
import androidx.room.Room
import com.example.weatherapp.data.local.db.WeatherRoomDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalModuleProvider {

    @Provides
    fun provideWeatherCurrentDayDao(database: WeatherRoomDatabase) = database.weatherCurrentDayDao()

    @Provides
    fun provideWeatherHourDao(database: WeatherRoomDatabase) = database.weatherHourDao()

    @Provides
    fun provideWeatherOneDayDao(database: WeatherRoomDatabase) = database.weatherOneDayDao()

    @Provides
    fun provideWeatherHourThreeDaysDao(database: WeatherRoomDatabase) = database.weatherHourThreeDaysDao()

    @Provides
    fun provideWeatherThreeDaysDao(database: WeatherRoomDatabase) = database.weatherThreeDaysDao()

    @Provides
    @Singleton
    fun providesLocalDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        WeatherRoomDatabase::class.java,
        "weatherDB"
    ).build()
}