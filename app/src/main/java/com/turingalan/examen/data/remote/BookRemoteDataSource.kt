package com.turingalan.examen.data.remote

import com.turingalan.examen.data.BookDataSource
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.remote.model.BookRemote
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class BookRemoteDataSource @Inject constructor(
    private val api: BookApi,
    private val scope: CoroutineScope
): BookDataSource {

    override suspend fun readAllByQuery(search: String): Result<List<Book>> {
        try {
            val response = api.readAllByQuery(search)
            val finalList = mutableListOf<Book>()
            return if (response.isSuccessful) {
                val body = response.body()!!
                for (result in body.docs) {
                    val remoteBook = result.toExternal()
                    remoteBook?.let {
                        finalList.add(it)
                    }
                }


                Result.success(finalList)
            } else {
                Result.failure(RuntimeException("Error code: ${response.code()}"))
            }
        } catch (e: Exception) {
            return Result.failure(e)
        }

    }

    override suspend fun readOne(id: String): Result<Book> {
        TODO("Not yet implemented")
    }

    override suspend fun insert(book: Book) {
        TODO("Not yet implemented")
    }
}
fun BookRemote.toExternal(): Book {
    return Book(
        id = this.key,
        title = this.title,
        authors = this.author_name ?: listOf(),
        publicationYear = this.first_publish_year
    )
}
