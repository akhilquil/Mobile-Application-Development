package com.example.affirmationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AffirmationDemo()
        }
    }
}

data class Affirmation(val image: Int,val text: String)

@Composable
fun AffirmationDemo(){
    val affImages = listOf(
        Affirmation(R.drawable.a, text = "Sun is very Red"),
        Affirmation(R.drawable.b, text = "Sun is over the Mountain"),
        Affirmation(R.drawable.c, text = "Sky is Blue"),
        Affirmation(R.drawable.desert, text = "Sand is Red")
    )
    LazyColumn(verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        items(affImages){
            aff->
            AffirmationLayout(aff)
        }
    }
}

@Composable
fun AffirmationLayout(a: Affirmation){
    Card {
        Column {
            Image(
                painter = painterResource(id=a.image),
                contentDescription = a.text,
                modifier = Modifier.fillMaxSize().padding(8.dp)
                    .height(200.dp)
            )
            Text(text = a.text, fontSize = 24.sp, modifier = Modifier.padding(top=10.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AffirmationPreview(){
    AffirmationDemo()
}
