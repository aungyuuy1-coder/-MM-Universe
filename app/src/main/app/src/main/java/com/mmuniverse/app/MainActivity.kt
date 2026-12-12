package com.mmuniverse.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UniverseApp()
        }
    }
}

@Composable
fun UniverseApp() {
    var coins by remember { mutableIntStateOf(1000) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF10111B))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text(
                "MM UNIVERSE",
                color = Color(0xFF00E5FF),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Welcome to your Universe",
                color = Color.White,
                fontSize = 17.sp
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF202438)
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("MY COINS", color = Color.LightGray)
                    Text(
                        "$coins",
                        color = Color(0xFFFFD54F),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                "MISSIONS & REWARDS",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Button(onClick = { coins += 100 }) {
                Text("Claim 100 Demo Coins")
            }

            Text(
                "DEVELOPER CONTROL",
                color = Color(0xFF00E5FF),
                fontWeight = FontWeight.Bold
            )

            Text(
                "MM Universe • Version 1.0",
                color = Color.Gray
            )
        }
    }
}
