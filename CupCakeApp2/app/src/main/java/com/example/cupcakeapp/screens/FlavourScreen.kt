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

@Composable
fun FlavorScreen(onNext:()->Unit,onCancel:()->Unit,viewModel: OrderViewModel){
    var flavors=listOf("Chocolate","Vanilla","Red velvet")

    Column (Modifier.fillMaxSize().padding(15.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text("Choose flavor", fontSize = 20.sp, color = Color.Magenta)
        Spacer(Modifier.height(25.dp))
        flavors.forEach { flavor->
            Button(onClick={
                viewModel.setFlavor(flavor)
                onNext()
            }, Modifier.fillMaxWidth().padding(vertical = 4.dp)) {Text(flavor) }
        }
        Spacer(Modifier.height(25.dp))
        OutlinedButton(onClick=onCancel) {
            Text("cancel order")
        }
    }
}