package com.visittest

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.visittest.ui.theme.VisitTestTheme
import com.visittest.ui.theme.fon
import com.visittest.ui.theme.image_fon

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VisitTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Center(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Center(modifier: Modifier = Modifier) {
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize().background(fon)) {
        Image(
            bitmap = ImageBitmap.imageResource(R.drawable.android_logo),
            contentDescription = null,
            modifier = modifier.size(150.dp, 150.dp).background(image_fon)
        )
        Text(
            text = "Kirill Kyzmin",
            fontSize = 40.sp
        )
        Text(
            text = "Java developer",
            fontSize = 25.sp
        )
        Text(
            text = "Group: b22-191-1з",
            fontSize = 25.sp
        )
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = modifier.fillMaxSize()
        ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                bitmap = ImageBitmap.imageResource(R.drawable.phone),
                contentDescription = null,
                modifier = modifier.size(25.dp, 25.dp)
            )
            Text(
                text = "+ 8 (951) 198-98-19",
                fontSize = 25.sp
            )
        }
    }
}