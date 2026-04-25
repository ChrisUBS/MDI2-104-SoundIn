package com.example.mdi2_104_soundin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mdi2_104_soundin.ui.theme.MDI2104SoundInTheme

data class Task(
    val title: String,
    val isCompleted: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoApp() {
    var taskInput by remember { mutableStateOf("") }
    val taskList = remember { mutableStateListOf<Task>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Todo Task App") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Challenge 1 (class 4)
            OutlinedTextField(
                value = taskInput,
                onValueChange = { taskInput = it },
                label = { Text("Enter a task") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            // end challenge 1 (class 4)

            // Challenge 2 (class 4)
            Button(
                onClick = {
                    if (taskInput.isNotBlank()) {
                        val task = Task(title = taskInput.trim())
                        taskList.add(task)
                        taskInput = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Task")
            }

            Spacer(Modifier.height(16.dp))
            // end challenge 2 (class 4)

            // Challenge 3 (class 4)
            if(taskList.isEmpty()) {
                Text(
                    text = "No tasks yet",
                    style = MaterialTheme.typography.bodyLarge
                )
                // end challenge 3 (class 4)
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(taskList) { index, task ->
                        TaskItem(
                            task = task,
                            onCheckedChange = { isChecked ->
                                taskList[index] = task.copy(isCompleted = isChecked)
                            },
                            onDeleteClick = {
                                taskList.removeAt(index)
                            }
                        )
                    }
                }
            }
        }
    }
}

// Challenge 4 (class 4)
@Composable
fun TaskItem(
    task: Task,
    onCheckedChange: (Boolean) -> Unit,
    onDeleteClick: () -> Unit
    // end challenge 4 (class 4)
) {
    // Challenge 5 (class 4)
    Card(
        modifier = Modifier.fillMaxWidth(),
        // elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
            // end challenge 5 (class 4)
        ) {
            Row(
                modifier = Modifier.weight(1f)
            ) {
                Checkbox(
                    checked = task.isCompleted,
                    onCheckedChange = onCheckedChange
                )

                Text(
                    text = task.title,
                    modifier = Modifier.padding(top=14.dp),
                    textDecoration = if(task.isCompleted) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )
            }

            // Challenge 6 (class 4)
            Button(
                onClick = {
                    onDeleteClick()
                }
            ) {
                Text("Delete")
            }
            // end challenge 6 (class 4)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TodoAppPreview() {
    TodoApp()
}