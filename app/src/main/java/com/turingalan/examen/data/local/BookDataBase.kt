package com.turingalan.examen.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [BookEntity::class],
    version = 2
)
abstract class BookDataBase: RoomDatabase() {
    abstract fun getBookDao(): BookDao
}