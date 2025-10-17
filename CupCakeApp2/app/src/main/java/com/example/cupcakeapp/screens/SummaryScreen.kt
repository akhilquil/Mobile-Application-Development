package com.example.cupcakeapp.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cupcakeapp.viewmodel.OrderViewModel

@Composable
fun SummaryScreen(onCancel:()->Unit,viewModel: OrderViewModel){
    var summary: String=viewModel.getOrderSummary()
    var context= LocalContext.current
    Column(modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Text("Summary")
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            shareOrder(context,summary)
        })
        {
            Text("Send Order")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick =onCancel)
        {
            Text("Cancel Order")
        }
    }
}
fun shareOrder(context: Context, summary: String){
    val intent= Intent(Intent.ACTION_SEND).apply {
        type="text/plain"
        putExtra(Intent.EXTRA_TEXT,summary)
    }
    context.startActivity(Intent.createChooser(intent,"Share order details"))

}