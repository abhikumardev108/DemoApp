package com.example.demoapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.demoapplication.ui.theme.DemoApplicationTheme
import kotlinx.coroutines.delay


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    InputUser()
                    Greeting(
                        name = "Kotlin",
                        modifier = Modifier.padding(innerPadding)
                    )
                  //  finish()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
    }

    override fun onStop() {
        super.onStop()
    }

    override fun onResume() {
        super.onResume()
    }

    override fun onPause() {
        super.onPause()
    }

    override fun onRestart() {
        super.onRestart()
    }

    override fun onDestroy() {
        super.onDestroy()
    }

}




@Composable
fun InputUser(){
    Column {
        Row {
            TextField()
            TextField()
        }

        TextField()

        Button(modifier = Modifier.fillMaxWidth(1f).height(30.dp)) {
            Text("Submit")
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    class CreateUser() {
        fun Mydetails(): UserDetails {
            val myUser: UserDetails=UserDetails("Abhishek", "Kumar", "01/01/1990")
            Log.d("my_data",""+myUser)
            return myUser
        }
    }
    val FullName=CreateUser().Mydetails().firstName+" "+CreateUser().Mydetails().lastName
    val dob=CreateUser().Mydetails().dob
    Text(
        text = "Hello: $FullName"+"\nYour DOB: $dob ",
        modifier = modifier
    )
}
