package com.artspace

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.artspace.ui.theme.ArtSpaceTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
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
    val counter = remember { mutableIntStateOf(0) }
    val text = stringArrayResource(R.array.photos_text)
    val images = listOf(R.drawable.photo1, R.drawable.photo2, R.drawable.photo3, R.drawable.photo4, R.drawable.photo5)
    val isButtonNextEnabled = remember { mutableStateOf(true) }
    val isButtonPrevEnabled = remember {
        when {
            counter.intValue == 0 ->
            {
                mutableStateOf(false)
            } else ->
            {
                mutableStateOf(true)
            }
        }
    }

    Column(horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom,
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(bottom = 10.dp, top = 10.dp, start = 25.dp, end = 25.dp))
    {
        Row(modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween) {
            Box(
                modifier = modifier
                    .height(43.dp)
                    .width(100.dp)
                    .clip(shape = RoundedCornerShape(6.dp))
                    .background(Color.Gray)
            )
            {
                Button(enabled = isButtonPrevEnabled.value, modifier = Modifier.fillMaxSize(), colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Gray,
                    contentColor = Color.Black
                ), onClick = {
                        when{
                            counter.intValue == 0 -> {
                                isButtonPrevEnabled.value = false
                            } counter.intValue > 0 ->
                        {
                            counter.intValue--
                            when {
                                counter.intValue == 3 ->
                                {
                                    isButtonNextEnabled.value = true
                                }
                            }
                        }
                        }
                }) {
                    Text("<- Prev", fontSize = 15.sp)
                }
            }

            Box(
                modifier = modifier
                    .height(43.dp)
                    .width(100.dp)
                    .clip(shape = RoundedCornerShape(6.dp))
                    .background(Color.Gray)
            )
            {
                Button(enabled = isButtonNextEnabled.value, modifier = Modifier.fillMaxSize(), colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Gray,
                    contentColor = Color.Black
                ), onClick = {
                    when{
                        counter.intValue == 4 -> {
                            isButtonNextEnabled.value = false
                        } counter.intValue < 4 ->
                        {
                            counter.intValue++
                            when {
                                counter.intValue == 1 ->
                                {
                                    isButtonPrevEnabled.value = true
                                }
                            }
                        }
                    }
                }) {
                    Text("Next ->", fontSize = 15.sp)
                }
            }
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = 10.dp, top = 50.dp, start = 25.dp, end = 25.dp))
    {
        Box(modifier = modifier
            .height(310.dp)
            .width(340.dp)
            .clip(shape = RoundedCornerShape(6.dp))
            .fillMaxSize(),
            contentAlignment = Alignment.TopCenter)
        {

            Image(
                bitmap = ImageBitmap.imageResource(images[counter.intValue]),
                contentDescription = null,
                modifier = Modifier
                    .height(255.dp)
                    .width(340.dp),
                alignment = Alignment.TopCenter
            )
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
            .padding(bottom = 10.dp, top = 10.dp, start = 25.dp, end = 25.dp)) {
        Box(modifier = modifier
            .clip(shape = RoundedCornerShape(6.dp))
            .background(Color.Gray)
            .padding(10.dp),
            contentAlignment = Alignment.TopCenter)
        {
            Text(text = text[counter.intValue],
                modifier = modifier)
        }
    }
}