package com.mendhie.shoppy.data.di

import android.app.Application
import androidx.room.Room
import com.mendhie.shoppy.data.database.ShoppyDao
import com.mendhie.shoppy.data.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Singleton
    @Provides
    fun providesDatabase(app: Application, callback: AppDatabase.DbCallback)
      = Room.databaseBuilder(app, AppDatabase::class.java, "instantbuy_db")
            .fallbackToDestructiveMigration()
            .addCallback(callback)
            .build()

    @Singleton
    @Provides
    fun providesDoa(db: AppDatabase): ShoppyDao = db.storeDoa()

    @Singleton
    @Provides
    fun provideAppScope() = CoroutineScope(SupervisorJob())

}