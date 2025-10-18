package com.example.gatitosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaPrincipal()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "GatitosApp",
                        style = TextStyle(
                            fontFamily = FontFamily.Cursive,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFB388EB))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* y que pasa*/ },
                containerColor = Color(0xFFE1BEE7)
            ) {
                Text("+", fontSize = 24.sp, color = Color.Black)
            }
        },
        bottomBar = {
            BottomAppBar(containerColor = Color(0xFFD1C4E9)) {
                Text(
                    text = "© 2025 GatitosApp",
                    modifier = Modifier.padding(16.dp),
                    color = Color.Black
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color(0xFFF3E5F5))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            TextoBienvenida()
            Spacer(modifier = Modifier.height(16.dp))
            TarjetaGatito()
        }
    }
}

@Composable
fun TextoBienvenida() {
    Text(
        text = "Bienvenidos",
        style = TextStyle(
            fontFamily = FontFamily.Cursive,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6A1B9A),
            textAlign = TextAlign.Center
        ),
        modifier = Modifier.fillMaxWidth()
    )
    Text(
        text = "Mia mia mia miauuuuu mia mia miau miau",
        style = TextStyle(
            fontFamily = FontFamily.Serif,
            fontSize = 16.sp,
            color = Color(0xFF4A148C),
            textAlign = TextAlign.Center
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
    )
}

@Composable
fun TarjetaGatito() {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD1C4E9)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(12.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.gatitokawai),
                contentDescription = "gatito kawaii",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(8.dp)
            )


            Text(
                text = "Gatito kawaii",
                color = Color(0xFF4A148C),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif
            )
            Text(
                text = "Los gatitos son pura ternura y compañía. ¡Adóptalos en tu corazón!",
                color = Color.Black,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.SansSerif
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    PantallaPrincipal()
}