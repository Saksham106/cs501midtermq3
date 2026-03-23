package com.example.cs501_midtermq3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.cs501_midtermq3.ui.theme.Cs501_midtermq3Theme
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.fillMaxWidth


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cs501_midtermq3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StudentListScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun StudentListScreen(modifier: Modifier = Modifier) {

    val students = listOf(
        "Alice", "Bob", "Charlie", "Dana", "Eric",
        "Fatima", "Grace", "Hiro", "Isabel", "Jack",
        "Karen", "Luis", "Maya", "Nate", "Olivia",
        "Priya", "Quinn", "Ravi", "Sara", "Tom"
    )

    LazyColumn(modifier = modifier.fillMaxSize()) {

        items(students) { name ->

            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = name,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}