package com.reysl.mylibrary.ui.screens.bookdetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.hilt.navigation.compose.hiltViewModel
import com.reysl.mylibrary.ui.viewmodel.BookDetailsViewModel
import com.reysl.mylibrary.ui.screens.bookdetails.tabs.BookInfoTab
import com.reysl.mylibrary.ui.screens.bookdetails.tabs.NotesTab
import com.reysl.mylibrary.ui.screens.bookdetails.tabs.QuotesTab
import com.reysl.mylibrary.util.ImageUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailsScreen(
    bookId: Long,
    onNavigateBack: () -> Unit,
    viewModel: BookDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableStateOf(0) }
    
    LaunchedEffect(bookId) {
        viewModel.loadBook(bookId)
    }
    
    val book = uiState.book
    
    if (book == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(book.title) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Табы (фиксированные сверху)
            TabRow(selectedTabIndex = selectedTabIndex) {
                Tab(
                    selected = selectedTabIndex == 0,
                    onClick = { selectedTabIndex = 0 },
                    text = { Text("Информация") }
                )
                Tab(
                    selected = selectedTabIndex == 1,
                    onClick = { selectedTabIndex = 1 },
                    text = { Text("Заметки") }
                )
                Tab(
                    selected = selectedTabIndex == 2,
                    onClick = { selectedTabIndex = 2 },
                    text = { Text("Цитаты") }
                )
            }
            
            // Содержимое табов (скроллируемое)
            when (selectedTabIndex) {
                0 -> {
                    // Таб "Информация" - скроллируемый Column
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Большая обложка
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .clip(RoundedCornerShape(16.dp))
                        ) {
                            val context = LocalContext.current
                            if (book.coverUri != null) {
                                val imageUri = ImageUtils.getImageUri(context, book.coverUri)
                                AsyncImage(
                                    model = imageUri ?: book.coverUri,
                                    contentDescription = book.title,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Surface(
                                    modifier = Modifier.fillMaxSize(),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = book.title,
                                            style = MaterialTheme.typography.headlineMedium
                                        )
                                    }
                                }
                            }
                        }
                        
                        // Название и автор
                        Column {
                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = book.author,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        
                        // Прогресс
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Прогресс",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "${book.currentPage} / ${book.totalPages} стр.",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Slider(
                                value = book.currentPage.toFloat(),
                                onValueChange = { newValue ->
                                    viewModel.updateBookProgress(book, newValue.toInt())
                                },
                                valueRange = 0f..book.totalPages.toFloat(),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        
                        // Рейтинг
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Рейтинг:", style = MaterialTheme.typography.titleMedium)
                            (1..5).forEach { rating ->
                                IconButton(
                                    onClick = { viewModel.updateBookRating(book, rating) }
                                ) {
                                    Icon(
                                        Icons.Default.Star,
                                        contentDescription = "$rating звезд",
                                        tint = if (book.rating != null && rating <= book.rating) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.3f)
                                        }
                                    )
                                }
                            }
                        }
                        
                        // Информация о книге
                        BookInfoTab(book = book)
                    }
                }
                1 -> NotesTab(bookId = bookId)
                2 -> QuotesTab(bookId = bookId)
            }
        }
    }
}

