package com.suryavanshi.cyberrakshakam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF071521)
private val CardColor = Color(0xFF102638)
private val Accent = Color(0xFF00D9A6)
private val White = Color(0xFFEAF5FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CyberRakshakamApp()
        }
    }
}

@Composable
fun CyberRakshakamApp() {
    var selected by remember { mutableStateOf("Dashboard") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = CardColor,
            onPrimary = Background,
            onBackground = White,
            onSurface = White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(16.dp)
        ) {
            Text(
                text = "☀ साइबर सूर्यवंशीम् रक्षकम्",
                color = Accent,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "सुरक्षा • ज्ञान • सतर्कता",
                color = White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "नमस्ते! Welcome",
                color = White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "आपके डिजिटल संसार की सुरक्षा का केंद्र",
                color = White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                item {
                    FeatureCard(
                        "🛡 सुरक्षा केंद्र",
                        "साइबर सुरक्षा की स्थिति और सुझाव",
                        selected
                    ) { selected = "Security" }
                }
                item {
                    FeatureCard(
                        "🌐 नेटवर्क जानकारी",
                        "अपने डिवाइस के नेटवर्क की जानकारी",
                        selected
                    ) { selected = "Network" }
                }
                item {
                    FeatureCard(
                        "🔐 पासवर्ड परीक्षक",
                        "पासवर्ड की मजबूती जाँचें",
                        selected
                    ) { selected = "Password" }
                }
                item {
                    FeatureCard(
                        "📁 फाइल हैश",
                        "फाइल की SHA-256 पहचान जाँचें",
                        selected
                    ) { selected = "File Hash" }
                }
                item {
                    FeatureCard(
                        "📚 साइबर विद्यापीठ",
                        "संस्कृत और हिंदी में सुरक्षा शिक्षा",
                        selected
                    ) { selected = "Academy" }
                }
                item {
                    FeatureCard(
                        "ℹ ऐप परिचय",
                        "इस ऐप के उद्देश्य और जानकारी",
                        selected
                    ) { selected = "About" }
                }
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "वर्तमान अनुभाग: $selected",
                        color = Accent,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "यह ऐप केवल अपने डिवाइस और अधिकृत सिस्टम की सुरक्षा के लिए बनाया जा रहा है।",
                        color = White.copy(alpha = 0.65f),
                        fontSize = 12.sp
                    )
                }
            }

            Text(
                text = "संरक्षणं परमं धर्मः",
                color = Accent,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    selected: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                color = Accent,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = description,
                color = White.copy(alpha = 0.75f),
                fontSize = 13.sp
            )
        }
    }
}
