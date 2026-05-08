package com.automissedcall.smsreply.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.automissedcall.smsreply.ui.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    val settingsState by viewModel.settings.collectAsState()
    val scrollState = rememberScrollState()

    settingsState?.let { settings ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Text("Auto Reply Message", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(
                value = settings.message,
                onValueChange = { viewModel.updateSettings(settings.copy(message = it)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Delay Before Sending", style = MaterialTheme.typography.titleLarge)
            val delays = listOf(0, 1, 5, 10, 30)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                delays.forEach { delay ->
                    FilterChip(
                        selected = settings.delayMinutes == delay,
                        onClick = { viewModel.updateSettings(settings.copy(delayMinutes = delay)) },
                        label = { Text("${delay}m") }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Exclusions", style = MaterialTheme.typography.titleLarge)
            ListItem(
                headlineContent = { Text("Exclude Unknown Numbers") },
                supportingContent = { Text("Don't reply to numbers not in contacts") },
                trailingContent = {
                    Switch(
                        checked = settings.excludeUnknown,
                        onCheckedChange = { viewModel.updateSettings(settings.copy(excludeUnknown = it)) }
                    )
                }
            )
            ListItem(
                headlineContent = { Text("Exclude All Contacts") },
                supportingContent = { Text("Only reply to unknown numbers") },
                trailingContent = {
                    Switch(
                        checked = settings.excludeContacts,
                        onCheckedChange = { viewModel.updateSettings(settings.copy(excludeContacts = it)) }
                    )
                }
            )
        }
    }
}
