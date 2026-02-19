package com.example.listadetareas

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskListViewModel : ViewModel() {

    private val _tasks = MutableLiveData<List<Task>>()
    val tasks: LiveData<List<Task>> = _tasks

    init {
        loadTasks()
    }

    private fun loadTasks() {
        // Simulate loading tasks from a data source
        val taskList = mutableListOf(
            Task(1, "Tarea 1"),
            Task(2, "Tarea 2"),
            Task(3, "Tarea 3")
        )
        _tasks.value = taskList
    }

    fun onTaskCheckedChanged(task: Task, isChecked: Boolean) {
        val currentTasks = _tasks.value?.toMutableList() ?: return
        val taskIndex = currentTasks.indexOfFirst { it.id == task.id }
        if (taskIndex != -1) {
            currentTasks[taskIndex] = task.copy(isCompleted = isChecked)
            _tasks.value = currentTasks
        }
    }
}
