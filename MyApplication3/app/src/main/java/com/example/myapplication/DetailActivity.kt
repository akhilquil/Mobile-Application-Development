package com.example.myapplication

import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberOverscrollEffect
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val studentName = intent.getStringExtra("StudentName")?:"Guest"
        setContent {
            Screen2(studentName)
        }
    }
}
@Composable
fun Screen2(name : String) {
    Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            Spacer(modifier= Modifier.height(16.dp))
        Text(text="Glad to meet you $name", fontSize = 25.sp)
        Column(modifier = Modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            var query by remember{ mutableStateOf("") }
            var meaning by remember{ mutableStateOf("") }
            val dictionary = mapOf("Ravi" to "507","Teja" to "420","Apple" to "Fruit")
            Spacer(modifier= Modifier.height(16.dp))
            OutlinedTextField(value=query, onValueChange = {query = it}, label = {Text("Enter a word")})
            Spacer(modifier= Modifier.height(16.dp))
            Button({meaning=dictionary[query]?:"Word not Found"}) {
                Text("Search Here")
            }
            Text(meaning)
        }
    }
}