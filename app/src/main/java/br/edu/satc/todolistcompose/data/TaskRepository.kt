package br.edu.satc.todolistcompose.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao
) {
    val allTasks: Flow<List<TaskData>> = taskDao.getAllTasks()

    suspend fun insert(task: TaskData) {
        taskDao.insert(task)
    }

    suspend fun update(task: TaskData) {
        taskDao.update(task)
    }
}