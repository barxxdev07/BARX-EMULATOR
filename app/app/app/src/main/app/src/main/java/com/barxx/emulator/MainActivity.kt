
package com.barxx.emulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF071426)
private val Panel = Color(0xFF102641)
private val Blue = Color(0xFF238BFF)
private val Cyan = Color(0xFF42D9FF)
private val White = Color(0xFFEAF4FF)
private val Muted = Color(0xFF8FA8C5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BarxApp()
        }
    }
}

@Composable
fun BarxApp() {
    var selectedTab by remember { mutableStateOf("Home") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {
                Text(
                    text = "BARX EMULATOR",
                    color = White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "ALL-IN-ONE GAMING PLATFORM",
                    color = Cyan,
                    fontSize = 11.sp,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(25.dp))

                when (selectedTab) {
                    "Home" -> HomeScreen()
                    "Library" -> SimpleScreen(
                        "GAME LIBRARY",
                        "Game kamu akan muncul di sini."
                    )
                    "Platforms" -> SimpleScreen(
                        "PLATFORMS",
                        "PS2  •  PSP  •  XBOX  •  PC"
                    )
                    "Settings" -> SimpleScreen(
                        "SETTINGS",
                        "Pengaturan BARX EMULATOR"
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Panel,
                            RoundedCornerShape(18.dp)
                        )
                        .padding(vertical = 14.dp),
                    horizontalArrangement =
                        Arrangement.SpaceAround
                ) {
                    listOf(
                        "Home",
                        "Library",
                        "Platforms",
                        "Settings"
                    ).forEach { tab ->
                        Column(
                            horizontalAlignment =
                                Alignment.CenterHorizontally,
                            modifier = Modifier.clickable {
                                selectedTab = tab
                            }
                        ) {
                            Text(
                                text = tab,
                                color = if (selectedTab == tab)
                                    Cyan else Muted,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.verticalScroll(
            rememberScrollState()
        )
    ) {
        Text(
            text = "WELCOME BACK",
            color = Muted,
            fontSize = 12.sp
        )

        Text(
            text = "Your Gaming Hub",
            color = White,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Panel,
                    RoundedCornerShape(22.dp)
                )
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "BARX CORE",
                    color = Cyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Your games.\nYour performance.",
                    color = White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Emulation made accessible.",
                    color = Muted,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "SUPPORTED PLATFORMS",
            color = White,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        listOf(
            "PlayStation 2" to "PS2",
            "PlayStation Portable" to "PSP",
            "Original Xbox" to "XBOX",
            "Windows PC" to "PC"
        ).forEach { platform ->
            PlatformCard(platform.first, platform.second)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun PlatformCard(name: String, shortName: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Panel,
                RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = shortName,
            color = Cyan,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = name,
            color = White,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun SimpleScreen(title: String, description: String) {
    Column {
        Text(
            text = title,
            color = White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = description,
            color = Muted,
            fontSize = 14.sp
        )
    }
}
