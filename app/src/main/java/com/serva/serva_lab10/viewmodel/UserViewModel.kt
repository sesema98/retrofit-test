package com.serva.serva_lab10.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.serva.serva_lab10.data.model.User
import com.serva.serva_lab10.data.repository.UserRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    private var allUsers: List<User> = emptyList()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                allUsers = repository.getUsers()
                _uiState.value = UserUiState.Success(allUsers)
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.message ?: "Error desconocido al cargar usuarios")
            }
        }
    }

    // 🔍 Filtro de búsqueda
    fun filterUsers(query: String) {
        if (query.isBlank()) {
            _uiState.value = UserUiState.Success(allUsers)
        } else {
            val filtered = allUsers.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.email.contains(query, ignoreCase = true) ||
                        it.company.name.contains(query, ignoreCase = true)
            }
            _uiState.value = UserUiState.Success(filtered)
        }
    }
}
