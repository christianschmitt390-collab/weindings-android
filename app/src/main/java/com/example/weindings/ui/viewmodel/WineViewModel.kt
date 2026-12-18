package com.example.weindings.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weindings.data.repository.WineRepository
import com.example.weindings.data.repository.WineResult
import com.example.weindings.domain.model.Wine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class WineListUiState {
    data object Loading : WineListUiState()
    data class Success(val wines: List<Wine>) : WineListUiState()
    data class Error(val message: String) : WineListUiState()
    data object Empty : WineListUiState()
}

@HiltViewModel
class WineViewModel @Inject constructor(
    private val wineRepository: WineRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<WineListUiState>(WineListUiState.Loading)
    val uiState: StateFlow<WineListUiState> = _uiState.asStateFlow()

    init {
        loadWines()
    }

    fun loadWines() {
        _uiState.value = WineListUiState.Loading

        viewModelScope.launch {
            when (val result = wineRepository.getWines()) {
                is WineResult.Success -> {
                    _uiState.value = if (result.data.isEmpty()) {
                        WineListUiState.Empty
                    } else {
                        WineListUiState.Success(result.data)
                    }
                }
                is WineResult.Error -> _uiState.value = WineListUiState.Error(result.message)
            }
        }
    }
}
