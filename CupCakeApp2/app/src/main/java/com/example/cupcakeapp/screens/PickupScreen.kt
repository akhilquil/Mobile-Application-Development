package com.example.cupcakeapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cupcakeapp.viewmodel.OrderViewModel
import java.nio.file.WatchEvent

@Composable
fun PickupScreen(onNext:()->Unit,onCancel:()->Unit,viewModel: OrderViewModel){
    var options=viewModel.getPickupOptions()
    Column (modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        Text("Choose pick up date", fontSize = 20.sp, color = Color.Blue)
        Spacer(modifier = Modifier.height(20.dp))
        options.forEach { date->
            Button(onClick = {
                viewModel.setDate(date)
                onNext()
            }, Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Text(date, fontSize = 16.sp)
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedButton(onClick =
            onCancel
        )  {
            Text("Cancel order")
        }

    }
}