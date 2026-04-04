package com.example.todoapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.model.Task
import com.example.todoapp.model.TaskViewModel

@Composable
fun TaskList(name: String,
             modifier: Modifier = Modifier,
             viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory(LocalContext.current))) {
    val tasks by viewModel.tasks.collectAsState()
    Column {
        LazyColumn(modifier = Modifier.safeDrawingPadding().padding(20.dp)) {
            itemsIndexed(tasks) { index, task ->
                TaskRow(
                    task,
                    onToggle = { viewModel.toggleTask(task) },
                    onRemove = { viewModel.removeTask(task) }
                )
                HorizontalDivider(thickness = 2.dp)
            }
        }
        TaskForm(onSubmit = { title -> viewModel.addTask(Task(title = title))})
    }
}