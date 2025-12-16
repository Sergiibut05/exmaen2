package com.turingalan.examen.di

import android.content.Context
import androidx.room.Room
import com.turingalan.examen.data.local.BookDao
import com.turingalan.examen.data.local.BookDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {


    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ): BookDataBase {


        val database = Room.databaseBuilder(context = applicationContext,
            BookDataBase::class.java,
            name = "character-db")
            .fallbackToDestructiveMigration(true)
            .build()
        return database
    }


    @Provides
    fun provideBookDao(
        database: BookDataBase
    ): BookDao {
        return database.getBookDao()
    }


}
