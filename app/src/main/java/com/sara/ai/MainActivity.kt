
package com.sara.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

private val Navy = Color(0xFF071426)
private val Blue = Color(0xFF168BFF)
private val Cyan = Color(0xFF55D9FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SaraApp()
        }
    }
}

@Composable
fun SaraApp() {
    var message by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("हिंदी") }

    var messages by remember {
        mutableStateOf(
            listOf(
                "नमस्ते! मैं SARA हूँ। आपकी AI सहायक।",
                "Hello! I am SARA, your AI assistant."
            )
        )
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            secondary = Cyan,
            background = Navy,
            surface = Color(0xFF10243D)
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF102D50), Navy)
                        )
                    )
                    .padding(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "SARA AI",
                            color = Cyan,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "SMART • RESPONSIVE • ASSISTANT",
                            color = Color.LightGray,
                            fontSize = 10.sp
                        )
                    }
                    Text(
                        "● ONLINE",
                        color = Color(0xFF64E6A5),
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.height(22.dp))

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF10243D)
                    ),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text(
                            "नमस्ते! Hello!",
                            color = Color.White,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "मैं SARA हूँ। आज मैं आपकी क्या मदद कर सकती हूँ?",
                            color = Color(0xFFB9D8F5),
                            fontSize = 15.sp
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("हिंदी", "English").forEach { item ->
                        FilterChip(
                            selected = language == item,
                            onClick = { language = item },
                            label = { Text(item) }
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))

                Text(
                    "CHAT",
                    color = Cyan,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    items(messages) { line ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF173454)
                            ),
                            shape = RoundedCornerShape(15.dp)
                        ) {
                            Text(
                                line,
                                color = Color.White,
                                modifier = Modifier.padding(13.dp)
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            if (language == "हिंदी")
                                "यहाँ अपना सवाल लिखें..."
                            else "Type your message..."
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(18.dp)
                )

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {
                        if (message.isNotBlank()) {
                            val question = message
                            val reply =
                                if (language == "हिंदी")
                                    "SARA: आपका संदेश मिल गया। AI जवाब सुविधा अगले चरण में जोड़ी जाएगी।"
                                else
                                    "SARA: Message received. AI replies will be connected in the next step."

                            messages = messages + listOf(
                                "You: $question",
                                reply
                            )
                            message = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Blue
                    )
                ) {
                    Text(
                        if (language == "हिंदी") "भेजें" else "Send"
                    )
                }
            }
        }
    }
}
