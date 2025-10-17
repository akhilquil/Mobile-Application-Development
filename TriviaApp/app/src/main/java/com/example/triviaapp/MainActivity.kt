package com.example.triviaapp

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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.triviaapp.data.Question


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController= rememberNavController()
            NavHost(navController,startDestination="title")
            {
                composable("title")
                {
                    TitleScreen(navController)
                }
                composable("GameScreen")
                {
                    GameScreen(navController)
                }

            }
        }
    }
}
@Composable
fun TitleScreen(navController: NavController){
    Column(Modifier.fillMaxSize().wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement=Arrangement.Center)
    {
        Text("welcome to quiz game", fontSize =30.sp, color = Color.Green)
        Spacer(Modifier.height(20.dp))
        Button(onClick={
            navController.navigate("GameScreen")
        })
        {
            Text("Start Game")
        }
    }
}
@Composable
fun GameScreen(navController: NavController) {
    val question = Question(
        text = "which language supports android ?",
        option = listOf("java", "c", "kotlin", "python"),
        answer = "kotlin"
    )

    var selectOption by remember { mutableStateOf<String?>(null) }
    var showResult by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().wrapContentSize(Alignment.Center))

    {
        Text(question.text, fontSize = 20.sp, color = Color.Red)
        Spacer(Modifier.height(15.dp))
        for(option in question.option)
        {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp))
            {
                RadioButton(selected=selectOption==option,
                    onClick = {
                        selectOption=option
                    })
                Text(option)
                Spacer(Modifier.height(10.dp))
            }
        }
        Button(onClick = {
            showResult=true
        })
        {
            Text("submit")
        }
        Spacer(Modifier.height(15.dp))
        if(showResult){
            Text(if(selectOption==question.answer)"correct" else "wrong")
        }
    }
}