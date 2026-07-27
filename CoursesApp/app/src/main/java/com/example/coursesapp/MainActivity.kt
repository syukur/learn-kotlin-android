package com.example.coursesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursesapp.ui.theme.CoursesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            CoursesAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CourseApp(
                        topics = DataSource.topics,
                        cell = 2,
                        modifier = Modifier.padding(innerPadding)
                    )
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}


@Composable
fun CourseItem(
    topic: Topic,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(68.dp),
        shape = RoundedCornerShape(10.dp) // ✅ 4 pojok rounded
    ){
        Row() {
            Image(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(68.dp),
                painter = painterResource(topic.imageResourceId),
                contentDescription = null,
                contentScale = ContentScale.Fit
            )
            Column(
                modifier = Modifier.padding()
            ) {
                Text(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                        bottom = 8.dp
                    ),
                    text = stringResource(topic.titleResourceId),
                    fontSize = 14.sp
                )
                Row(
                    modifier = Modifier.padding(start = 16.dp)
                ) {
//                    Image(
//                        painterResource(R.drawable.ic_grain),
//                        contentDescription = null
//                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_grain),
                        contentDescription = null
                    )
                    Text(
                        text = topic.numberOfCourses.toString(),
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CourseApp(
    modifier: Modifier = Modifier,
    topics: List<Topic>,
    cell: Int
){
    LazyVerticalGrid(
        columns = GridCells.Fixed(cell),
        modifier = modifier
            .fillMaxSize()
            .padding(
                top =8.dp,
                start = 8.dp
            )
        ,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(topics.size){ index ->
            CourseItem(topic = topics[index])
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
    CoursesAppTheme {
//        Greeting("Android")
//        val topic = DataSource.topics.get(12)
//        CourseItem(topic = topic )
        CourseApp(topics = DataSource.topics, cell = 2)
    }
}