package com.gadgetsager.categoryrecorder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CategoryRecorderScreen()
            }
        }
    }
}

@Composable
fun CategoryRecorderScreen() {
    var selectedCategory by remember {
        mutableStateOf("PERSONAL")
    }

    val categories = listOf(
        "COMEDY",
        "BUSINESS",
        "PERSONAL",
        "IDEAS"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "CATEGORY RECORDER",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("SELECT A CATEGORY")

        Spacer(modifier = Modifier.height(12.dp))

        categories.forEach { category ->
            Button(
                onClick = { selectedCategory = category },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(category)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Selected: $selectedCategory")

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("RECORD")
        }
    }
}
