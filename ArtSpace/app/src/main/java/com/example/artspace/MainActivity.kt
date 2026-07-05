package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.ContentScale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    ArtSpaceLayout()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceLayout(
    modifier: Modifier = Modifier
){

    var indexArtwork: Int by remember { mutableIntStateOf(0) }
    var selectedArtwork = artWorks.get(indexArtwork)

   // var scrollState = rememberScrollState()

    Column(
        modifier = modifier
            //.fillMaxWidth()
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 50.dp)
            //.verticalScroll(scrollState)
        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        ArtworkWall(
            modifier = Modifier.weight(0.6f),
            image = selectedArtwork.image
        )
        //Spacer(modifier = Modifier.height(60.dp))

        ArtworkDescriptor(
            modifier = Modifier.weight(0.2f),
            title = selectedArtwork.title,
            artist =  selectedArtwork.artis,
            year = selectedArtwork.year
        )
        //Spacer(modifier = Modifier.height(30.dp))

        DisplayController(
            modifier = Modifier.weight(0.2f),
            previousOnClick = {
                if(indexArtwork > 0)
                    indexArtwork--
                else
                    indexArtwork = 5
            },
            nextOnClick = {
                // 0,1,2,3,4,5
                if(indexArtwork < 5)
                    indexArtwork++
                else
                    indexArtwork = 0
            }
        )

    }
}

@Composable
fun ArtworkWall(
    modifier: Modifier = Modifier,
    image: Int
){

    Surface(
        modifier = modifier
            .fillMaxWidth(),
        shadowElevation = 8.dp,        // ← ini yang bikin efek shadow
        //shape = RoundedCornerShape(8.dp)

    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, Color(0xFFEEEEF8)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                modifier = Modifier
                    .padding(10.dp)
                    .aspectRatio(1f)
                ,
                painter = painterResource( image),
                contentDescription = null,
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun ArtworkDescriptor(
    modifier: Modifier = Modifier,
    title: String,
    artist: String,
    year: String
){
    Row(
        modifier = modifier.padding(start = 15.dp, end = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .background(Color(0xFFE8E8F0))
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            Text(
                text = title
            )
            Row() {
                Text(
                    text = artist,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = " (" + year + ")"
                )
            }

        }
    }
}

@Composable
fun DisplayController(
    modifier: Modifier = Modifier,
    previousOnClick: () -> Unit,
    nextOnClick: () -> Unit,

){
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ){
        NavigationButton(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            textButton = stringResource(R.string.btn_previous),
            onClick = previousOnClick
        )

        NavigationButton(
            modifier = Modifier
                .weight(1f)
                .padding(
                    start = 8.dp
                ),
            textButton = stringResource(R.string.btn_next),
            onClick = nextOnClick
        )
    }
}

@Composable
fun NavigationButton(
    modifier: Modifier = Modifier,
    textButton: String,
    onClick: ()-> Unit
){
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(
            text = textButton,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ArtworkLayoutPreview(){
    ArtSpaceTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
        ) {
            ArtSpaceLayout()
        }
    }
}

data class Artwork(
    val title: String,
    val artis: String,
    val year: String,
    val image: Int
)

val artWorks = listOf<Artwork>(
    Artwork(
        title = "Black & White Woman Face",
        artis = "Elfathan",
        year = "2026",
        image = R.drawable.artwork_1
    ),
    Artwork(
        title = "Yellow Fish & Blue Water",
        artis = "Danish",
        year = "2027",
        image = R.drawable.artwork_2
    ),
    Artwork(
        title = "Coffe on a book ",
        artis = "Jibran",
        year = "2028",
        image = R.drawable.artwork_3
    ),
    Artwork(
        title = "Lamp In The Blue",
        artis = "Azka",
        year = "2029",
        image = R.drawable.artwork_4
    ),
    Artwork(
        title = "White Boat",
        artis = "Daukas",
        year = "2030",
        image = R.drawable.artwork_5
    ),
    Artwork(
        title = "City Sunset",
        artis = "Syathiri",
        year = "2031",
        image = R.drawable.artwork_6
    ),
)
