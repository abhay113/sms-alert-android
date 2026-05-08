package com.automissedcall.smsreply.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.automissedcall.smsreply.ui.viewmodel.SettingsViewModel

@Composable
fun HomeScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    val settingsState by viewModel.settings.collectAsState()

    settingsState?.let { settings ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (settings.enabled) "Service is ACTIVE" else "Service is DISABLED",
                style = MaterialTheme.typography.headlineMedium,
                color = if (settings.enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(32.dp))
            Switch(
                checked = settings.enabled,
                onCheckedChange = { viewModel.updateSettings(settings.copy(enabled = it)) }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Toggle to enable/disable auto reply functionality.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
