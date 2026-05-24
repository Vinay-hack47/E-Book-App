package com.example.ebook_app.domain.repo

import com.example.ebook_app.common.BookCategoryModel
import com.example.ebook_app.common.BookModel
import com.example.ebook_app.common.ResultState
import kotlinx.coroutines.flow.Flow

interface AllBookRepo {

    fun getAllBooks(): Flow<ResultState<List<BookModel>>>
    fun getAllCategory(): Flow<ResultState<List<BookCategoryModel>>>
    fun getAllBooksByCategory(category : String): Flow<ResultState<List<BookModel>>>
}