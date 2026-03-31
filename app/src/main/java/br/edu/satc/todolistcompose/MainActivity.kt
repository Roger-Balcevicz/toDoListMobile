package br.edu.satc.todolistcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import br.edu.satc.todolistcompose.data.AppDatabase
import br.edu.satc.todolistcompose.data.TaskRepository
import br.edu.satc.todolistcompose.data.ThemeMode
import br.edu.satc.todolistcompose.data.ThemePreferences
import br.edu.satc.todolistcompose.ui.screens.HomeScreen
import br.edu.satc.todolistcompose.ui.theme.ToDoListComposeTheme
import br.edu.satc.todolistcompose.ui.viewmodel.HomeViewModel
import br.edu.satc.todolistcompose.ui.viewmodel.HomeViewModelFactory

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(applicationContext) }
    private val repository by lazy { TaskRepository(database.taskDao()) }
    private val themePreferences by lazy { ThemePreferences(applicationContext) }

    private val viewModel: HomeViewModel by viewModels {
        HomeViewModelFactory(repository, themePreferences)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val tasks by viewModel.tasks.collectAsState()
            val themeMode by viewModel.themeMode.collectAsState()

            val useDarkTheme = when (themeMode) {
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            ToDoListComposeTheme(darkTheme = useDarkTheme) {
                HomeScreen(
                    tasks = tasks,
                    themeMode = themeMode,
                    onAddTask = viewModel::addTask,
                    onTaskCheckedChange = viewModel::updateTaskCompletion,
                    onThemeSelected = viewModel::setThemeMode
                )
            }
        }
    }
}