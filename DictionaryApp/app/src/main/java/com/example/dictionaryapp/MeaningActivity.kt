package com.example.dictionaryapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MeaningActivity : ComponentActivity() {

    // 🔹 A simple dictionary
    private val dictionary = mapOf(
        "apple" to "A fruit that is red or green in color.",
        "dog" to "A domesticated animal, often kept as a pet.",
        "computer" to "An electronic device for processing information."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Get the word from Intent
        val word = intent.getStringExtra("word")?.lowercase()?.trim()
        val meaning = dictionary[word] ?: "Not found"

        setContent {
            MeaningScreen(word ?: "", meaning)
        }
    }
}

@Composable
fun MeaningScreen(word: String, meaning: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Word: $word", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Meaning: $meaning", style = MaterialTheme.typography.bodyLarge)
    }
}
