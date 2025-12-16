package com.turingalan.examen.data.remote.model

data class BookListRemote(
    val docs: List<BookRemote>
)

data class BookRemote(
    val key:String,
    val title:String = "",
    val author_name:List<String>? = listOf(),
    val first_publish_year:Int = 9999,
)