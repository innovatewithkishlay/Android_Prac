package com.example.sem6android

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sem6android.ui.theme.Sem6AndroidTheme
import kotlinx.coroutines.delay
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Sem6AndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
//                        GridScreen()
//                        CircularProgressExample()
//                        AutoProgressExample()
//                        RatingApp()
//                        SimpleListLazyColumn()
//                        SimpleListLazyRow()
                        SimpleGrid()
                    }

                }
            }
        }
    }
}


//LAZY COLUMN
@Composable
fun SimpleListLazyColumn() {
    val fruits = listOf("kish", "kishu", "kishlay");
    LazyColumn() {
        items(fruits) { fruit ->
            Text(
                text = fruit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            )
        }
    }
}

//LAZY ROW
@Composable
fun SimpleListLazyRow(){
    val names=listOf("kishu","kishlay","arkdeep");
    LazyRow(){
        items(names){name->
            Text(
                text=name,
                modifier=Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            )
        }
    }
}

//LAZY VERTICAL GRID
@Composable
fun SimpleGrid(){
    val items=(1..20).map{"Item: $it"}
    LazyVerticalGrid(
        columns=GridCells.Fixed(3),
        contentPadding=PaddingValues(8.dp)
    ) {
        items(items){item->
            Card(
                modifier = Modifier
                    .padding(10.dp)
            ){
                Box(
                contentAlignment = Alignment.Center,
                    modifier=Modifier.fillMaxSize()
                ){
                    Text(
                        text=item,
                        color=Color.Blue
                    )
                }
            }
        }
    }
}
//@Composable
//fun NestedList(modifier: Modifier = Modifier) {
//    val itemList = List(20) { "Nested item ${it + 1}" }
//
//    LazyColumn(
//        modifier = modifier
//            .fillMaxSize()
//            .background(Color.Yellow)
//    ) {
//        items(itemList) { item ->
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(8.dp)
//            ) {
//                Text(text = item, modifier = Modifier.padding(16.dp))
//            }
//        }
//    }
//}

//@Composable
//fun StudentsList() {
//    val students = listOf(
//        "Rahul", "Vijay", "Kartik", "Kishlay", "Rohan", "Sneha",
//        "Riya", "Karan", "Ankit", "Neha", "Arjun", "Rohit"
//    )
//
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//        items(students) { student ->
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(10.dp)
//                    .clickable { }
//            ) {
//                Box(
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(Color.Red)
//                ) {
//                    Text(
//                        text = student,
//                        fontSize = 25.sp,
//                        fontStyle = FontStyle.Italic,
//                        modifier = Modifier.padding(16.dp),
//                        color = Color.White
//                    )
//                }
//            }
//        }
//    }
//}

//@Composable
//fun GridScreen() {
//    val items = (1..20).map { "Item $it" }
//
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2),
//        horizontalArrangement = Arrangement.spacedBy(8.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp),
//        contentPadding = PaddingValues(9.dp),
//        modifier = Modifier.fillMaxSize()
//    ) {
//        items(items) { item ->
//            GridItem(item)
//        }
//    }
//}

//@Composable
//fun GridItem(text: String) {
//
//    val randomColor = Color(
//        red = Random.nextInt(256),
//        green = Random.nextInt(256),
//        blue = Random.nextInt(256),
//        alpha = 255
//    )
//
//    Box(
//        modifier = Modifier
//            .height(90.dp)
//            .fillMaxWidth()
//            .background(
//                color = randomColor,
//                shape = RoundedCornerShape(16.dp)
//            ),
//        contentAlignment = Alignment.Center
//    ) {
//        Text(
//            text = text,
//            fontSize = 30.sp,
//        )
//    }
//}

//
//@Composable
//fun CircularProgressExample() {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ) {
//        CircularProgressIndicator(
//            modifier = Modifier.size(60.dp),
//            color = Color.Blue,
//            strokeWidth = 6.dp
//        )
//    }
//}

//@Composable
//fun LinearProgressExample() {
//    Box(
//        modifier = Modifier.fillMaxSize(),
//        contentAlignment = Alignment.Center
//    ) {
//        LinearProgressIndicator(
//            modifier = Modifier.fillMaxWidth(0.6f)
//        )
//    }
//}

//@Composable
//fun AutoProgressExample() {
//
//    var progress by remember { mutableStateOf(0f) }
//
//    LaunchedEffect(Unit) {  //launched effect mean it will run only at screen loads
//        while (progress < 1f) {
//            delay(300)
//            progress += 0.01f
//        }
//    }
//
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        CircularProgressIndicator(progress = progress)
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        LinearProgressIndicator(
//            progress = progress,
//            modifier = Modifier.fillMaxWidth(0.3f)
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text("Loading ${(progress * 100).toInt()}%")
//    }
//}

//Activity on Autoprogress example
//@Composable
//fun McqScreen(){
//    Column(
//
//    ) { }
//}

//Learning Rating screen
//@Composable
//fun RatingApp(){
//    var rating by remember {mutableStateOf(0)}
//    val context = LocalContext.current
//    Column(
//        modifier=Modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ){
//        Text("Rate our App ⭐")
//        Spacer(modifier=Modifier.height(20.dp))
//        CustomRatingBar(
//            rating= rating,
//            onRatingChanged={
//                rating= it
//                Toast.makeText(context,"Your rate the $it", Toast.LENGTH_SHORT).show()
//            }
//        )
//        Spacer(modifier=Modifier.height(20.dp))
//        Text("Your Rating: $rating/5")
//    }
//}

//@Composable
//fun CustomRatingBar(
//    rating:Int,
//    maxRating:Int =5,
//    onRatingChanged:(Int)-> Unit
//){
//    Row{
//        for ( i in 1 .. maxRating){
//            Icon(
//                imageVector = Icons.Filled.Star,
//                contentDescription = "Star $i",
//                tint = if (i<=rating) Color(0xFFFFC107) else Color.Gray,
//                modifier = Modifier
//                    .size(45.dp)
//                    .padding(4.dp)
//                    .clickable{
//                        onRatingChanged(i)
//                    }
//            )
//        }
//    }
//}

