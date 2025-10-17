package com.example.wordapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                WordsApp()
            }
        }
    }
}

@Composable//Route Map
fun WordsApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(onWordClick = { word ->
                navController.navigate("detail/$word")
            })
        }

        composable( route = "detail/{word}",
            arguments = listOf(navArgument("word") { type = NavType.StringType })
        ) { backStackEntry ->
            val word = backStackEntry.arguments?.getString("word") ?: ""
            DetailScreen(word = word)
        }
    }
}

@Composable
fun HomeScreen(onWordClick: (String) -> Unit) {
    val words = listOf("Apple", "Banana", "Cherry", "Date")

    Column(modifier = Modifier.padding(16.dp)
        .fillMaxSize()
        .wrapContentSize(),)   // centers content in both directions
    {
        Text("Words List", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))

        words.forEach { word ->
            Text(
                text = word,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onWordClick(word) }
                    .padding(8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun DetailScreen(word: String) {
    Surface(modifier = Modifier.fillMaxSize().wrapContentSize().padding(16.dp)) {
        Text(
            text = "Selected Word: $word",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}