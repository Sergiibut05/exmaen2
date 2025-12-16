package com.turingalan.examen.data.local

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class BookLocalDataSource @Inject constructor(
    private val scope: CoroutineScope,
    private val bookDao: BookDao
): BookDataSource {
    override suspend fun readAllByQuery(search: String): Result<List<Book>> {
        TODO("Not yet implemented")
    }

    override suspend fun insert(book: Book) {
        val entity = book.toEntity()
        bookDao.insert(entity)
    }

    override suspend fun readOne(id: String): Result<Book> {
        val entity = bookDao.readBookById(id)
        return if(entity == null){
            Result.failure(RuntimeException())
        }
        else {
            Result.success(entity.toModel())
        }
    }
}