package com.jump.envelopapp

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
import com.jump.envelopapp.ui.budget.BudgetScreen
import com.jump.envelopapp.ui.colorpicker.BasicColorPicker
import com.jump.envelopapp.ui.colorpicker.ColorPickerScreen
import com.jump.envelopapp.ui.theme.EnvelopAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnvelopAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    BudgetScreen(
//                        paddingValues = innerPadding
//                    )

//                    ColorPickerScreen(
////                        paddingValues = innerPadding
//                    )
                    BasicColorPicker()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    EnvelopAppTheme {
        Greeting("Android")
    }
}