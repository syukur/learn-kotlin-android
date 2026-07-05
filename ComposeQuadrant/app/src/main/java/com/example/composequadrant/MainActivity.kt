package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    QuadrantSceen()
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

@Composable
fun QuadrantSceen(modifier: Modifier = Modifier){
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.weight(1f)) {
            CardInfo(
                stringResource(R.string.title_1),
                stringResource(R.string.content_1),
                0xFFEADDFF,
                modifier = Modifier.weight(1f)
            )
            CardInfo(
                stringResource(R.string.title_2),
                stringResource(R.string.content_2),
                0xFFD0BCFF,
                modifier = Modifier.weight(1f)
            )
        }
        Row(Modifier.weight(1f)) {
            CardInfo(
                stringResource(R.string.title_3),
                stringResource(R.string.content_3),
                0xFFB69DF8,
                modifier = Modifier.weight(1f)
                )
            CardInfo(
                stringResource(R.string.title_4),
                stringResource(R.string.content_4),
                0xFFF6EDFF,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun CardInfo(
    title: String,
    content: String,
    bgColor: Long,
    modifier: Modifier = Modifier
){
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(Color(bgColor))
            .padding(16.dp)
            .fillMaxSize()
    ){
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(
                    bottom = 16.dp
                )

        )
        Text(
            text = content,
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {
       // Greeting("Android")
//        CardInfo(
//            title = "Text composable",
//            content = "Displays text and follows the recommended Material Design guidelines.",
//            bgColor = 0xFFEADDFF
//        )
        
       QuadrantSceen()

    }
}