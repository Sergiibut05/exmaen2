package com.turingalan.examen.data

import com.turingalan.examen.data.model.Book


// TODO Completar con los métodos necesarios
interface BookDataSource {
    suspend fun readAllByQuery(search: String): Result<List<Book>>
    suspend fun readOne(id:String):Result<Book>
    suspend fun insert(book: Book)
}