package com.automissedcall.smsreply.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.automissedcall.smsreply.data.CallHistoryDao
import com.automissedcall.smsreply.data.CallHistoryEntry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val callHistoryDao: CallHistoryDao
) : ViewModel() {

    val historyEntries: StateFlow<List<CallHistoryEntry>> = callHistoryDao.getAllHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun clearHistory() {
        viewModelScope.launch {
            callHistoryDao.clearAll()
        }
    }
}
