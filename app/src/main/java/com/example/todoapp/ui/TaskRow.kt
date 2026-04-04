package com.example.todoapp.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.model.Task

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