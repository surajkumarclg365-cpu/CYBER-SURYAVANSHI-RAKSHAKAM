package com.suryavanshi.cyberrakshakam

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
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

data class NetworkSnapshot(
    val connection: String,
    val internet: String,
    val networkType: String,
    val localIp: String
)

private fun readNetworkInfo(context: Context): NetworkSnapshot {
    val manager = context.getSystemService(
        Context.CONNECTIVITY_SERVICE
    ) as ConnectivityManager

    val network = manager.activeNetwork
    val capabilities = network?.let {
        manager.getNetworkCapabilities(it)
    }

    if (network == null || capabilities == null) {
        return NetworkSnapshot(
            "कनेक्शन उपलब्ध नहीं",
            "इंटरनेट उपलब्ध नहीं",
            "कोई सक्रिय नेटवर्क नहीं",
            "उपलब्ध नहीं"
        )
    }

    val wifi = capabilities.hasTransport(
        NetworkCapabilities.TRANSPORT_WIFI
    )
    val mobile = capabilities.hasTransport(
        NetworkCapabilities.TRANSPORT_CELLULAR
    )
    val ethernet = capabilities.hasTransport(
        NetworkCapabilities.TRANSPORT_ETHERNET
    )

    val type = when {
        wifi -> "Wi-Fi"
        mobile -> "Mobile Data"
        ethernet -> "Ethernet"
        else -> "अन्य नेटवर्क"
    }

    val internetAvailable =
        capabilities.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_INTERNET
        )

    val validated =
        capabilities.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_VALIDATED
        )

    val internetStatus = when {
        validated -> "इंटरनेट उपलब्ध है"
        internetAvailable -> "नेटवर्क है, इंटरनेट सत्यापित नहीं"
        else -> "इंटरनेट उपलब्ध नहीं"
    }

    val addresses = manager.getLinkProperties(network)
        ?.linkAddresses
        ?.mapNotNull { link ->
            val address = link.address
            if (!address.isLoopbackAddress &&
                !address.isLinkLocalAddress
            ) {
                address.hostAddress?.substringBefore('%')
            } else {
                null
            }
        }
        ?.distinct()
        ?.joinToString("\n")
        ?: ""

    return NetworkSnapshot(
        connection = "कनेक्टेड",
        internet = internetStatus,
        networkType = type,
        localIp = addresses.ifBlank { "उपलब्ध नहीं" }
    )
}

@Composable
fun CyberRakshakamApp() {
    var selected by remember {
        mutableStateOf("Dashboard")
    }

    val context = LocalContext.current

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

            if (selected == "Network") {
                NetworkInfoScreen(
                    context = context,
                    onBack = { selected = "Dashboard" }
                )
            } else if (selected == "Password") {
                PasswordCheckerScreen(
                    onBack = { selected = "Dashboard" }
                )
            } else {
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
                            "साइबर सुरक्षा की स्थिति और सुझाव"
                        ) { selected = "Security" }
                    }

                    item {
                        FeatureCard(
                            "🌐 नेटवर्क जानकारी",
                            "अपने डिवाइस के नेटवर्क की जानकारी"
                        ) { selected = "Network" }
                    }

                    item {
                        FeatureCard(
                            "🔐 पासवर्ड परीक्षक",
                            "पासवर्ड की मजबूती जाँचें"
                        ) { selected = "Password" }
                    }

                    item {
                        FeatureCard(
                            "📁 फाइल हैश",
                            "फाइल की SHA-256 पहचान जाँचें"
                        ) { selected = "File Hash" }
                    }

                    item {
                        FeatureCard(
                            "📚 साइबर विद्यापीठ",
                            "संस्कृत और हिंदी में सुरक्षा शिक्षा"
                        ) { selected = "Academy" }
                    }

                    item {
                        FeatureCard(
                            "ℹ ऐप परिचय",
                            "इस ऐप के उद्देश्य और जानकारी"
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
                    modifier = Modifier.align(
                        Alignment.CenterHorizontally
                    ),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun NetworkInfoScreen(
    context: Context,
    onBack: () -> Unit
) {
    var snapshot by remember {
        mutableStateOf(readNetworkInfo(context))
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "🌐 नेटवर्क जानकारी",
            color = Accent,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "आपके फोन की वास्तविक नेटवर्क स्थिति",
            color = White.copy(alpha = 0.7f),
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(18.dp))

        NetworkInfoCard("📶 कनेक्शन स्थिति", snapshot.connection)
        NetworkInfoCard("🌍 इंटरनेट स्थिति", snapshot.internet)
        NetworkInfoCard("📡 नेटवर्क प्रकार", snapshot.networkType)
        NetworkInfoCard("🔢 स्थानीय IP Address", snapshot.localIp)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                snapshot = readNetworkInfo(context)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Accent,
                contentColor = Background
            )
        ) {
            Text("⟳ जानकारी Refresh करें")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("← Dashboard पर वापस जाएँ")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "सुरक्षा सुझाव: अनजान Wi-Fi नेटवर्क पर संवेदनशील जानकारी साझा न करें।",
            color = Accent,
            fontSize = 13.sp
        )
    }
}

@Composable
fun NetworkInfoCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(15.dp)
        ) {
            Text(
                text = title,
                color = Accent,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                color = White,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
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
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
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


@Composable
fun PasswordCheckerScreen(onBack: () -> Unit) {
    var password by remember { mutableStateOf("") }

    val hasLower = password.any { it.isLowerCase() }
    val hasUpper = password.any { it.isUpperCase() }
    val hasDigit = password.any { it.isDigit() }
    val hasSpecial = password.any { !it.isLetterOrDigit() }
    val longEnough = password.length >= 14

    val passed = listOf(
        hasLower, hasUpper, hasDigit, hasSpecial
    ).count { it }

    val strength = when {
        password.isEmpty() -> "पासवर्ड दर्ज करें"
        longEnough && passed >= 3 -> "मजबूत"
        password.length >= 10 && passed >= 2 -> "मध्यम"
        else -> "कमजोर"
    }

    val suggestions = buildList {
        if (password.length < 14) add("कम से कम 14 अक्षरों का लंबा पासफ्रेज़ रखें।")
        if (!hasLower) add("छोटे अक्षर शामिल करें।")
        if (!hasUpper) add("बड़े अक्षर शामिल करें।")
        if (!hasDigit) add("अंक शामिल करें।")
        if (!hasSpecial) add("विशेष चिह्न शामिल करें।")
        if (isEmpty()) add("अलग-अलग वेबसाइटों पर अलग पासवर्ड रखें।")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 12.dp)
    ) {
        Text(
            text = "🔐 पासवर्ड परीक्षक",
            color = Accent,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "अपने पासवर्ड की मजबूती जाँचें",
            color = White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("पासवर्ड दर्ज करें") },
            placeholder = { Text("अपना टेस्ट पासवर्ड लिखें") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = CardColor
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "पासवर्ड की स्थिति",
                    color = Accent,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = strength,
                    color = when (strength) {
                        "मजबूत" -> Accent
                        "मध्यम" -> Color.Yellow
                        "कमजोर" -> Color.Red
                        else -> White
                    },
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "लंबाई: ${password.length} अक्षर",
                    color = White
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "जाँच सूची",
            color = Accent,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        val checks = listOf(
            "कम से कम 14 अक्षर" to longEnough,
            "छोटे अक्षर" to hasLower,
            "बड़े अक्षर" to hasUpper,
            "अंक" to hasDigit,
            "विशेष चिह्न" to hasSpecial
        )

        checks.forEach { (label, passedCheck) ->
            Text(
                text = (if (passedCheck) "✓ " else "○ ") + label,
                color = if (passedCheck) Accent else White,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "सुरक्षा सुझाव",
            color = Accent,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        suggestions.forEach {
            Text(
                text = "• $it",
                color = White.copy(alpha = 0.8f),
                modifier = Modifier.padding(vertical = 3.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { password = "" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("पासवर्ड साफ करें")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("← Dashboard पर वापस जाएँ")
        }

        Text(
            text = "गोपनीयता: जाँच इसी फोन पर होती है। पासवर्ड सेव या इंटरनेट पर भेजा नहीं जाता।",
            color = Accent,
            fontSize = 12.sp
        )
    }
}
