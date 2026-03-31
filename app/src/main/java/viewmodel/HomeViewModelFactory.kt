package br.edu.satc.todolistcompose.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import br.edu.satc.todolistcompose.data.TaskRepository
import br.edu.satc.todolistcompose.data.ThemePreferences

class HomeViewModelFactory(
    private val repository: TaskRepository,
    private val themePreferences: ThemePreferences
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(repository, themePreferences) as T
        }
        throw IllegalArgumentException("ViewModel desconhecida")
    }
}