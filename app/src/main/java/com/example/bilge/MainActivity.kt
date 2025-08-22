package com.example.bilge

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bilge.ui.theme.BilgeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BilgeTheme {
                Surface() {
                    Sayfa()
                }

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Sayfa() {
    Scaffold(
        topBar = {
            TopAppBar(colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorResource(id = R.color.anaRenkKoyu),
                titleContentColor = colorResource(id = R.color.white)
            ),
                title = {Text(text = "İlham Ver")},
            )
        },
        content = {
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally)
            {
                Column(horizontalAlignment = Alignment.CenterHorizontally)  {
                    Image(painter = painterResource(id = R.drawable.pngegg), contentDescription = "", Modifier.width(200.dp))
                    Text(text = "Steve Jobs", color = Color.Red, fontWeight = FontWeight.Bold,
                        fontSize = 22.sp)
                }
                Text("Hayattaki en çok değer verdiğim şeyi parayla satın alamazsınız. Hayatta sahip olduğumuz en önemli kaynak açıkça zamandır. ",
                    modifier = Modifier.padding(all = 10.dp),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center)

                Button(onClick = { Log.e("Button", "İlham Verildi")},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red
                    )
                ){
                    Text(text = "İlham Ver")
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BilgeTheme {
        Sayfa()
    }
}