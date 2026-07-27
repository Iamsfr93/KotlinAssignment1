package com.example.kotlinassignment1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlinassignment1.ui.theme.KotlinAssignment1Theme

//SUM
fun  calculateSum(maxNumber : Int): Int{

var sum = 0
for( number in 1 ..maxNumber) {
sum = sum + number
}
    return sum
}

//Factorial

fun calculateFactorial(number: Int): Int {
    var factorial = 1
    for (currentNumber in number downTo 1) {
        factorial = factorial * currentNumber
    }
    return factorial
}
// lamda values
val factorialLambda = { number: Int ->
    var factorial = 1

    for (currentNumber in number downTo 1) {
        factorial = factorial * currentNumber
    }
     factorial
}
//Recursive Factorial
fun calculateFactorialRecursive(number: Int): Int {
    if (number <= 1) {
        return 1
    }
    return number * calculateFactorialRecursive(number - 1)

}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinAssignment1Theme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var sumResult by remember { mutableStateOf("") }
    var input by remember { mutableStateOf("") }
    var factorialResult by remember { mutableStateOf("") }
    var lambdaResult by remember { mutableStateOf("") }
    var recursiveResult by remember { mutableStateOf("") }
    Column(modifier = modifier.padding(16.dp)) {

        Text(

            text = "Kotlin Assignment 1"

        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = input,

            onValueChange = { input = it },

            label = { Text("Enter a Number") }

        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                val number = input.toIntOrNull() ?: 0

                sumResult = calculateSum(number).toString()

                factorialResult = calculateFactorial(number).toString()

                lambdaResult = factorialLambda(number).toString()

                recursiveResult = calculateFactorialRecursive(number).toString()

            }

        ) {

            Text("Calculate")

        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Sum = $sumResult")
        Text(text = "Iterative Factorial = $factorialResult")
        Text(text = "Lambda Factorial = $lambdaResult")
        Text(text = "Recursive Factorial = $recursiveResult")
    }
}




@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinAssignment1Theme {
        Greeting()
    }
}