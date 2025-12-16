package com.turingalan.examen.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query

@Dao
interface BookDao {
    @Insert(onConflict = REPLACE)
    suspend fun insert(book: BookEntity)

    @Query("SELECT * FROM book WHERE id = :id")
    suspend fun readBookById(id: String): BookEntity?
}
