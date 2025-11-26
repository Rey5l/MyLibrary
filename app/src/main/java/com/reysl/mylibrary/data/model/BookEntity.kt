package com.reysl.mylibrary.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val author: String,
    val year: Int? = null,
    val genre: String? = null,
    val coverUri: String? = null,
    val totalPages: Int,
    val currentPage: Int = 0,
    val status: String, // "planned", "reading", "finished"
    val rating: Int? = null, // 1-5
    val createdAt: Long = System.currentTimeMillis()
)

