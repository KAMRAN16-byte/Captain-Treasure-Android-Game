package com.kam.captaintreasure

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kam.captaintreasure.ui.theme.CaptainTreasureTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CaptainTreasureTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Captain_Treasure()
                }
            }
        }
    }
}

fun function(var0 : String,var1 : MutableState<Int>,var2 : MutableState<String>, var3 : MutableState<String>, var4 : MutableState<Int>,var5 : MutableState<String>){
    if(var4.value > 0){
        var2.value = var0
    if(Random.nextBoolean()){
        var3.value = "Treasure Found!"
        var1.value += 1
    }
    else{
        var3.value = "Storm a head, Take cover!!!"
        var4.value -= 10
        if (var4.value == 0) var5.value = "Game Over!!!"
    }
    }
}
@Composable
fun Captain_Treasure() {
    val treasure = remember {
        mutableStateOf(0)
    }
    val direction = remember {
        mutableStateOf("No Direction!")
    }
    val event = remember {
        mutableStateOf("No Event!")
    }
    val hp = remember {
        mutableStateOf(100)
    }
    val end = remember {
        mutableStateOf("")
    }
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {


        Column()
        {
            Text(text = "Treasure: ${treasure.value}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Ship HP: ${hp.value}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Direction: ${direction.value}")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Event: ${event.value}")
            Spacer(modifier = Modifier.height(16.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {


                Row {
                    Button(onClick = {
                        function("North", treasure, direction, event, hp, end)
                    }) {
                        Text(text = "North")
                        Icon(Icons.Default.KeyboardArrowUp,contentDescription = null)
                    }
                    Spacer(modifier = Modifier.width(90.dp))
                    Button(onClick = {
                        function("East", treasure, direction, event, hp, end)
                    }) {
                        Text(text = "East")
                        Icon(Icons.Default.KeyboardArrowRight,contentDescription = null)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = {
                        function("South", treasure, direction, event, hp, end)
                    }) {
                        Text(text = "South")
                        Icon(Icons.Default.KeyboardArrowDown,contentDescription = null)
                    }
                    Spacer(modifier = Modifier.width(90.dp))
                    Button(onClick = {
                        function("West", treasure, direction, event, hp, end)
                    }) {
                        Text(text = "West")
                        Icon(Icons.Default.KeyboardArrowLeft,contentDescription = null)
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = {
                        if(hp.value != 100 && treasure.value > 0 && end.value == ""){
                        hp.value += 10
                        treasure.value -= 1
                        }
                    }) {
                        Text(text = "Repair")
                        Icon(Icons.Default.Refresh,contentDescription = null)
                    }
                    Spacer(modifier = Modifier.width(90.dp))
                    Button(onClick = {
                        treasure.value = 0
                        direction.value = "No Direction!"
                        end.value = ""
                        hp.value = 100
                        event.value = "No Event!"

                    }) {
                        Text(text = "Reset")
                        Icon(Icons.Default.Refresh,contentDescription = null)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.width(310.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = end.value)
            }

        }
    }
}
@Preview
@Composable
fun Captain_TreasurePreview(){
    Captain_Treasure()
}