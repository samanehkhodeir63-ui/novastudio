package com.example.novastudio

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NovaApp()
        }
    }
}

@Composable
fun NovaApp() {
    var page by remember { mutableIntStateOf(0) }

    val bg = Color(0xFF0B1020)

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF9467FF),
            background = bg,
            surface = Color(0xFF19233A)
        )
    ) {
        Scaffold(
            containerColor = bg,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF141B2D)
                ) {
                    listOf("خانه", "خدمات", "پروفایل")
                        .forEachIndexed { index, title ->
                            NavigationBarItem(
                                selected = page == index,
                                onClick = { page = index },
                                icon = {
                                    Text(
                                        listOf("⌂", "✦", "●")[index],
                                        fontSize = 21.sp
                                    )
                                },
                                label = { Text(title) }
                            )
                        }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(20.dp)
            ) {
                Text(
                    "NOVA STUDIO",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    "خوش آمدی به دنیای خلاقیت",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(25.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    Color(0xFF773CDB),
                                    Color(0xFF2479D8)
                                )
                            ),
                            RoundedCornerShape(24.dp)
                        )
                        .padding(24.dp)
                ) {
                    Column {
                        Text(
                            "ایده‌هایت را بساز!",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "یک تجربه دیجیتال متفاوت.",
                            color = Color.White
                        )

                        Spacer(Modifier.height(18.dp))

                        Button(
                        
