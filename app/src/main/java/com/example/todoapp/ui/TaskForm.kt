package com.example.todoapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun TaskForm(onSubmit: (String) -> Unit) {
    var text by remember { mutableStateOf("") }

    Column() {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            placeholder = { Text(text = "タスクを入力してください") },
        )
        Button(onClick = {
            if(text.isNotBlank()) {
                onSubmit(text)
                text = ""
            }
        }) {
            Text("追加")
        }
    }
}