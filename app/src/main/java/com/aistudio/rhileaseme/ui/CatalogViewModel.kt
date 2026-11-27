package com.aistudio.rhileaseme.ui

import androidx.lifecycle.ViewModel
import com.aistudio.rhileaseme.data.LeaseCatalogRepository
import com.aistudio.rhileaseme.model.LeaseSystem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface CatalogUiState {
    data class Ready(val systems: List<LeaseSystem>) : CatalogUiState
}

class CatalogViewModel(
    private val repository: LeaseCatalogRepository = LeaseCatalogRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<CatalogUiState>(
        CatalogUiState.Ready(systems = repository.getCatalog())
    )
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    fun getSystemById(id: String): LeaseSystem? = repository.getSystemById(id)
}
