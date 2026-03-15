package com.example.eduskunta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduskunta.data.repository.MpRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.emptyList

class MpViewModel(private val repo: MpRepository) : ViewModel() {

    val mps = repo.allMps.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        emptyList()
    )

    fun refresh() {
        viewModelScope.launch {
            repo.refreshMps()
        }
    }

    fun ratingsFor(mpId: Int) = repo.getRatings(mpId)

    fun addRating(mpId: Int, positive: Boolean, comment: String) {
        viewModelScope.launch {
            repo.addRating(mpId, positive, comment)
        }
    }
}
