package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.local.BookDao.GenreCount
import kotlinx.coroutines.flow.Flow

class GetStatisticsUseCase(private val repository: BookRepository) {
    fun getFinishedBooksCount(): Flow<Int> = repository.getFinishedBooksCount()
    fun getTotalPagesRead(): Flow<Int?> = repository.getTotalPagesRead()
    fun getGenreDistribution(): Flow<List<GenreCount>> = repository.getGenreDistribution()
}

