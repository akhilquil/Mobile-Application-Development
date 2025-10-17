package com.example.abhi
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.abhi.R

import com.example.abhi.ui.theme.AbhiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRollerApp()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiceRollerApp() {
    Box(modifier = Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center){
        var dicevalue by remember { mutableStateOf(1) }
        var context= LocalContext.current
        Column {
            Image(
                painter = painterResource(id = getDiceImage(dicevalue)),
                contentDescription = "Dice Image",
                modifier = Modifier.size(150.dp)
            )
            Text("You rolled a $dicevalue")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                dicevalue=(1..6).random()
                Toast.makeText(context,"You rolled a $dicevalue",Toast.LENGTH_SHORT).show()
            }) {
                Text("Roll Dice")
            }
        }
    }
}

fun getDiceImage(dicevalue: Int): Int {
    return when (dicevalue) {
        1 -> R.drawable.d1
        2 -> R.drawable.d2
        3 -> R.drawable.d3
        4 -> R.drawable.d4
        5 -> R.drawable.d5
        else -> R.drawable.d6
    }
}