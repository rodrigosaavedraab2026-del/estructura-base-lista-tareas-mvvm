package com.example.listadetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.listadetareas.ui.theme.ListaDeTareasTheme

class MainActivity : ComponentActivity() {
    private val taskListViewModel: TaskListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListaDeTareasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskListScreen(
                        modifier = Modifier.padding(innerPadding),
                        taskListViewModel = taskListViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun TaskListScreen(modifier: Modifier = Modifier, taskListViewModel: TaskListViewModel) {
    val tasks by taskListViewModel.tasks.observeAsState(emptyList())

    LazyColumn(modifier = modifier) {
        items(tasks) { task ->
            TaskItem(task = task, onTaskCheckedChanged = { task, isChecked ->
                taskListViewModel.onTaskCheckedChanged(task, isChecked)
            })
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    onTaskCheckedChanged: (Task, Boolean) -> Unit
) {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = task.title, modifier = Modifier.weight(1f))
        Checkbox(
            checked = task.isCompleted,
            onCheckedChange = { isChecked ->
                onTaskCheckedChanged(task, isChecked)
            }
        )
    }
}