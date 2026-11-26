package com.recommendations

import android.content.Context
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.recommendations.ui.theme.RecommendationsTheme
import com.recommendations.ui.theme.fon
import java.lang.reflect.Field
import java.util.Arrays
import kotlin.math.max

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecommendationsTheme {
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
    val images = listOf(ImageBitmap.imageResource(R.drawable.photo_1), ImageBitmap.imageResource(R.drawable.photo_2), ImageBitmap.imageResource(R.drawable.photo_3), ImageBitmap.imageResource(R.drawable.photo_4), ImageBitmap.imageResource(R.drawable.photo_5), ImageBitmap.imageResource(R.drawable.photo_6), ImageBitmap.imageResource(R.drawable.photo_7), ImageBitmap.imageResource(R.drawable.photo_8), ImageBitmap.imageResource(R.drawable.photo_9), ImageBitmap.imageResource(R.drawable.photo_10), ImageBitmap.imageResource(R.drawable.photo_11), ImageBitmap.imageResource(R.drawable.photo_12), ImageBitmap.imageResource(R.drawable.photo_13), ImageBitmap.imageResource(R.drawable.photo_14), ImageBitmap.imageResource(R.drawable.photo_15), ImageBitmap.imageResource(R.drawable.photo_16), ImageBitmap.imageResource(R.drawable.photo_17), ImageBitmap.imageResource(R.drawable.photo_18), ImageBitmap.imageResource(R.drawable.photo_19), ImageBitmap.imageResource(R.drawable.photo_20), ImageBitmap.imageResource(R.drawable.photo_21), ImageBitmap.imageResource(R.drawable.photo_22), ImageBitmap.imageResource(R.drawable.photo_23), ImageBitmap.imageResource(R.drawable.photo_24), ImageBitmap.imageResource(R.drawable.photo_25), ImageBitmap.imageResource(R.drawable.photo_26), ImageBitmap.imageResource(R.drawable.photo_27), ImageBitmap.imageResource(R.drawable.photo_28), ImageBitmap.imageResource(R.drawable.photo_29), ImageBitmap.imageResource(R.drawable.photo_30), ImageBitmap.imageResource(R.drawable.photo_31))
    val image_string = stringArrayResource(R.array.text_array)
    val image_name = stringArrayResource(R.array.name_image_array)

    LazyColumn(modifier = modifier
        .fillMaxSize()
        .background(Color.White)
        .padding(10.dp),
        verticalArrangement = Arrangement.Center) {
            items(31) {
                Box(modifier = modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .background(fon)
                    .padding(start = 10.dp, end = 10.dp),
                    contentAlignment = Alignment.Center)
                {
                    Column(modifier = modifier,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        //Нужно загрузить в string и drawable фотографии
                        Text(image_name[it])
                        Image(
                            bitmap = images[it],
                            contentDescription = null
                        )
                        Text(image_string[it])
                    }
                }
            }
    }
}