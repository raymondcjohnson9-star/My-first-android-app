package com.jollylink.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Pine = Color(0xFF064E3B)
private val DeepGreen = Color(0xFF022C22)
private val FestiveGold = Color(0xFFFFD166)
private val Snow = Color(0xFFFFFDF5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JollyLinkTheme {
                JollyLinkHome()
            }
        }
    }
}

@Composable
private fun JollyLinkTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = FestiveGold,
            secondary = Color(0xFFE85D5D),
            background = DeepGreen,
            surface = Pine,
            onPrimary = DeepGreen,
            onBackground = Snow,
            onSurface = Snow
        ),
        content = content
    )
}

@Composable
private fun JollyLinkHome() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DeepGreen
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF0B6B4B), DeepGreen, Color(0xFF071D18))
                    )
                )
                .padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("✦  JOLLYLINK", color = FestiveGold, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                Text("GUEST MODE", color = Snow.copy(alpha = 0.75f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text("The season is better\ntogether.", color = Snow, fontSize = 34.sp, lineHeight = 40.sp, fontWeight = FontWeight.Bold)
            Text(
                "Connect • Celebrate • Share Happiness",
                color = FestiveGold,
                fontSize = 14.sp
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0E5A43))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("🎄  YOUR FESTIVE SPACE", color = FestiveGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Make this season memorable", color = Snow, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "Bring your people closer with messages, greetings, games and shared moments.",
                        color = Snow.copy(alpha = 0.82f),
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = FestiveGold),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Start celebrating", color = DeepGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Text("EXPLORE JOLLYLINK", color = FestiveGold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            FeatureCard("Friends & family", "Stay close to your favourite people", "👥")
            FeatureCard("Chats & moments", "Share messages, photos and voice notes", "💬")
            FeatureCard("Greeting studio", "Create festive wishes to share anywhere", "🎁")
            FeatureCard("Games & surprises", "Enjoy challenges and Secret Santa", "✨")

            Spacer(modifier = Modifier.weight(1f))
            Text(
                "Made for togetherness  •  JOLLYLINK",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Snow.copy(alpha = 0.6f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, symbol: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF104735))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(symbol, fontSize = 25.sp)
            Column(modifier = Modifier.padding(start = 14.dp)) {
                Text(title, color = Snow, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Snow.copy(alpha = 0.72f), fontSize = 12.sp)
            }
        }
    }
}
