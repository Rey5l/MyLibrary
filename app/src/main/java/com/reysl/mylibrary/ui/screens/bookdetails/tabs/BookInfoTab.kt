package com.reysl.mylibrary.ui.screens.bookdetails.tabs

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.reysl.mylibrary.data.model.BookEntity

@Composable
fun BookInfoTab(book: BookEntity) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        InfoRow("Жанр", book.genre ?: "Не указан")
        InfoRow("Год", book.year?.toString() ?: "Не указан")
        InfoRow("Статус", when (book.status) {
            "planned" -> "Хочу прочитать"
            "reading" -> "Читаю"
            "finished" -> "Прочитал"
            else -> book.status
        })
        InfoRow("Страниц", "${book.totalPages}")
        InfoRow("Прочитано", "${book.currentPage}")
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

