package com.example.counterappviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IncrementCount()
        }
    }
}

@Composable
fun IncrementCount()
{
    //create instance for CounterViewModel class
    val c:CounterViewModel = viewModel()
    //convert counter var of LiveData<T> to state type
    val counter by c.counter.observeAsState()
    Column(modifier=Modifier.padding(top=350.dp,start=35.dp).fillMaxSize()
        .wrapContentSize(Alignment.Center))
    {

        Text(text="Count: ${counter}", fontSize = 25.sp,modifier=Modifier.wrapContentSize(Alignment.Center))
        Row(modifier=Modifier.padding(10.dp).fillMaxSize()){
            Button(onClick={c.increment()}){
                Text(text="Increment")
            }
            Button(onClick={c.decrement()}){
                Text(text="Decrement")
            }
            Button(onClick={c.reset()}){
                Text(text="Reset")
            }}
    }

}