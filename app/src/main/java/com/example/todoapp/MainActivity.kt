package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.model.Task
import com.example.todoapp.model.TaskViewModel
import com.example.todoapp.ui.theme.TodoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String,
             modifier: Modifier = Modifier,
             viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory(LocalContext.current))) {
    var text by remember { mutableStateOf("") }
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
        Column {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text(text = "タスクを入力してください") },
            )
                Button(onClick = {
                    if(text.isNotBlank()) {
                        viewModel.addTask(Task(title = text))
                        text = ""
                    }
                }) {
                    Text("追加")
                }
        }
    }
}

@Composable
fun TaskRow(task: Task, onToggle: () -> Unit, onRemove: () -> Unit) {
    Row(
        modifier = Modifier.padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = {
                onToggle()
            },
        )
        Text(
            text = task.title,
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = {
            onRemove()
        }) {
            Icon(imageVector = Icons.Default.Delete, contentDescription = "削除")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TodoAppTheme {
        Greeting("Android")
    }
}