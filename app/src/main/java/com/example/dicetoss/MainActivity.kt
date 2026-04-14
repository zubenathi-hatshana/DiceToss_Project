package com.example.dicetoss

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceTossApp()
        }
    }
}

@Composable
fun DiceTossGame(modifier: Modifier = Modifier) {
    //Declare variables...
    var diceVlue by remember {mutableStateOf(1) }

    //User prediction input
    var predictionText by remember {mutableStateOf("")}

    //Message
    var message by remember {mutableStateOf("")}

    //Game score
    var wins by remember {mutableStateOf(0)}
    var losses by remember {mutableStateOf(0)}

    //Dice images
    val diceImage =
        //Use a when function to add dice images
        when(diceVlue) {
            1 -> R.drawable.dice_1
            2 -> R.drawable.dice_2
            3 -> R.drawable.dice_3
            4 -> R.drawable.dice_4
            5 -> R.drawable.dice_5
            else -> R.drawable.dice_6
        }
    //Add a column...
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        //Add the tittle text
        Text(
            text = "Dice Toss Game",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Blue
        )
        //Add vertical space
        Spacer(modifier = Modifier.height(20.dp))

        //Add input text
        Text(
            text = "Enter your dice prediction (1 - 6)"
        )
        //Add vertical space
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = predictionText,
            onValueChange = {predictionText = it},

            label = {Text("Prediction")},
            singleLine = true
        )

        //Add vertical space
        Spacer(modifier = Modifier.height(20.dp))

        //Add dice image
       Image(
           painter = painterResource(diceImage),
           contentDescription = diceVlue.toString()
       )
        //Add vertical space
        Spacer(modifier = Modifier.height(20.dp))

        //Add a button
        /*Button(onClick = {diceVlue = (1..6).random()}) {
            Text(
                text = stringResource(R.string.toss)
            )
        }*/

        Button(onClick = {
            //Validation
            if(predictionText.isEmpty()) {
                message = "Please enter a dice number!"
                return@Button
            }

            //Declare a prediction variable...
            val prediction = predictionText.toIntOrNull()

            if (prediction == null || prediction < 1 || prediction > 6){
                message = "Enter a valid number between 1 and 6!"
                return@Button
            }

            //Roll dice...
            //diceVlue = Random.nextInt(1,7)
            diceVlue = (1..6).random()

            //Compare
            if(prediction == diceVlue) {
                wins++
                message = "You won! dice was $diceVlue"
            }else{
                losses++
                message = "You lost! dice was $diceVlue"
            }

            //Clear prediction after toss
            predictionText = ""
        }) {
            Text("TOSS DICE",
                color = Color.Cyan

            )
        }
        //Add vertical space
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = message,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        //Add vertical space
        Spacer(modifier = Modifier.height(20.dp))

        /*Text(
            text = "Wins: $wins | Losses: $losses",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )*/

        //Used a row to add different colors for wins and losses

        Row {
            Text(
                text = "Wins : $wins",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Green
            )
            Text(
                text = " | ",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold

            )
            Text(
                text = "Losses : $losses",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red
            )
        }
    }
}

@Preview
@Composable
fun DiceTossApp() {
    //Load the image from the drawables folder
    Image(painter = painterResource(R.drawable.pic),
        //Content discription is null because is for decoration
        contentDescription = null,
        //Make the image fill the sctreen
        modifier = Modifier.fillMaxSize(),
        //crop the image so it fills the screen without streching
        contentScale = ContentScale.Crop
    )

    DiceTossGame(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center))
}