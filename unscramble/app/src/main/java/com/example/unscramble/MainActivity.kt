
package com.example.unscramble
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UnscrambleApp()
        }

    }

}
@JvmOverloads
@Composable

fun UnscrambleApp(gameViewModel: GameViewModel = viewModel()) {

    val currentWord by gameViewModel.currentScrambledWord.observeAsState("")

    val wordCount by gameViewModel.wordCount.observeAsState(0)

    val score by gameViewModel.score.observeAsState(0)



    var userGuess by remember { mutableStateOf("") }

    val isGameOver by gameViewModel.isGameOver.observeAsState(false)



    Surface(modifier = Modifier.fillMaxSize()) {

        if (isGameOver) {

            // Final Score Screen

            Column(

                modifier = Modifier.fillMaxSize(),

                verticalArrangement = Arrangement.Center,

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(text = "Game Over!", style = MaterialTheme.typography.headlineMedium)

                Text(text = "Final Score: $score", style = MaterialTheme.typography.bodyLarge)

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = { gameViewModel.resetGame() }) {

                    Text("Play Again")

                }

            }

        } else {

            // Game Screen

            Column(

                modifier = Modifier

                    .fillMaxSize()

                    .padding(16.dp),

                verticalArrangement = Arrangement.Center,

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Text(text = "Unscramble the word!", style = MaterialTheme.typography.headlineMedium)

                Spacer(modifier = Modifier.height(20.dp))

                Text(text = currentWord, style = MaterialTheme.typography.headlineLarge)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(

                    value = userGuess,

                    onValueChange = { userGuess = it },

                    label = { Text("Enter your guess") }

                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {

                    gameViewModel.checkUserGuess(userGuess)

                    userGuess = ""

                }) {

                    Text("Submit")

                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Word Count: $wordCount")

                Text(text = "Score: $score")

            }

        }

    }

}
