package com.example.cambiodecolor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.cambiodecolor.ui.theme.CambiodecolorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var colorFondo by remember { mutableStateOf(Color.White) }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorFondo),
                contentAlignment = Alignment.Center
            ) {
                Button(onClick = {
                    colorFondo = Color(
                        (0..255).random(),
                        (0..255).random(),
                        (0..255).random()
                    )
                }) {
                    Text("Cambiar Color")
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
    CambiodecolorTheme {
        Greeting("Android")
    }
}
}