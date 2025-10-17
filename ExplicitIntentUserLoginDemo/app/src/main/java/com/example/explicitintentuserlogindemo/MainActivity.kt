package com.example.explicitintentuserlogindemo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.explicitintentuserlogindemo.ui.theme.ExplicitIntentUserLoginDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginPage()
        }
    }
}

@Composable
fun LoginPage(){
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context: Context= LocalContext.current

    Column(modifier = Modifier.padding(20.dp).fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(painter = painterResource(R.drawable.cvrlogo),
            contentDescription = "CVR Logo",
            modifier = Modifier.fillMaxWidth().size(400.dp))

        Spacer(modifier = Modifier.padding(20.dp))

        TextField(value = username , onValueChange = {username=it}, label = {Text(text = "Enter Username")})

        TextField(value = password , onValueChange = {password=it}, label = {Text(text = "Enter Password")})

        Spacer(modifier = Modifier.padding(20.dp))

        Button(onClick = {
            if (username=="AbhiS" && password=="abhi1234"){
                val intent= Intent(context, SecondActivity::class.java)
                intent.putExtra("Username" ,username)
                context.startActivity(intent)
            }
            else{
                Toast.makeText(context,"Login Unsuccessful", Toast.LENGTH_SHORT).show()
            }
        }) {

            Text(text = "Click Here to Login")
        }
    }


}
