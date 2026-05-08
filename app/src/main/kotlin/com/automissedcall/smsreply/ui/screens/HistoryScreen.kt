package com.automissedcall.smsreply.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.automissedcall.smsreply.ui.viewmodel.HistoryViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(viewModel: HistoryViewModel = hiltViewModel()) {
    val history by viewModel.historyEntries.collectAsState()
    val dateFormat = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())

    LazyColumn {
        items(history) { entry ->
            ListItem(
                headlineContent = { Text(entry.phoneNumber) },
                supportingContent = { 
                    Text("${dateFormat.format(Date(entry.timestamp))} - ${entry.status}")
                },
                trailingContent = {
                    Text(if (entry.status == "SENT") "✅" else "❌")
                }
            )
            HorizontalDivider()
        }
    }
}
