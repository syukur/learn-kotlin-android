package com.example.businesscardapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardapp.ui.theme.BusinessCardAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                  BusinessCardApp()
                }
            }
        }
    }
}


@Composable
fun BusinessCardApp(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFD2E7D4))
    ) {
       TopCard(
           modifier = Modifier
               .weight(1f)
               .fillMaxWidth()

       )
       ButtomCard(modifier = Modifier
           .weight(1f)
           .fillMaxWidth()
       )
    }
}

@Composable
fun TopCard(modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
//            .border(
//                width = 1.dp,
//                color = Color.Black
//            )
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .background(Color(0xFF073042))
        )

        Text(
            text = "Jennifer Doe",
            fontSize = 50.sp,
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            text = "Android Developer Extraordinaire",
            color = Color(0xFF0D683C),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp)
        )
    }
}

@Composable
fun ButtomCard(modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
//            .border(
//                width = 1.dp,
//                color = Color.Black,
//            )
            .padding( bottom = 60.dp)
    ) {

        Column(horizontalAlignment = Alignment.Start) {
            ContactItem(
                Icons.Default.Phone,
                "+62123456789"
            )
            ContactItem(
                Icons.Default.Share,
                "@AndroidDev"
            )
            ContactItem(
                Icons.Default.Email,
                "jen.doe@android.com"
            )
        }

    }
}


@Composable
fun ContactItem(
    icon: ImageVector,
    label: String
){
    Row( modifier = Modifier.padding(bottom = 10.dp) ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF0D683C),
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = label,
            Modifier.padding(
                start = 5.dp,
                bottom = 5.dp
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardAppTheme {
        BusinessCardApp()
    }
}