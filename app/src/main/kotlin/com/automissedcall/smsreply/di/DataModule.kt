package com.automissedcall.smsreply.di

import android.content.Context
import androidx.room.Room
import com.automissedcall.smsreply.data.AppDatabase
import com.automissedcall.smsreply.data.CallHistoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "auto_reply_db"
        ).build()
    }

    @Provides
    fun provideCallHistoryDao(database: AppDatabase): CallHistoryDao {
        return database.callHistoryDao()
    }
}
