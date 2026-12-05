package com.sara.ai
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.ui.platform.LocalContext
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF08090F)
private val Panel = Color(0xFF15151F)
private val Red = Color(0xFFFF334F)
private val Pink = Color(0xFFFF7185)
private val White = Color(0xFFF5F5F5)
private val Muted = Color(0xFF9999AA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SaraDashboard()
        }
    }
}

@Composable
fun SaraDashboard() {
    val context = LocalContext.current
    var command by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("SYSTEM READY") }
    var response by remember {
        mutableStateOf("नमस्ते! मैं SARA हूँ।")
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Background,
            surface = Panel
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF19101A), Background)
                        )
                    )
                    .padding(12.dp)
            ) {
                // HEADER
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "S A R A",
                            color = Red,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            "SMART ARTIFICIAL RESPONSE ASSISTANT",
                            color = Muted,
                            fontSize = 9.sp
                        )
                    }

                    Text(
                        "● $status",
                        color = Color(0xFF63E6A5),
                        fontSize = 11.sp
                    )
                }

                Spacer(Modifier.height(12.dp))
                Button(
    onClick = {
        if (Settings.canDrawOverlays(context)) {
            context.startService(
                Intent(context, SaraFloatingService::class.java)
            )
        } else {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            )
            context.startActivity(intent)
        }
    },
    colors = ButtonDefaults.buttonColors(
        containerColor = Color(0xFFFF334F)
    ),
    modifier = Modifier.fillMaxWidth()
) {
    Text("ACTIVATE FLOATING SARA")
}

                // MAIN DASHBOARD
                BoxWithConstraints(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    if (maxWidth >= 650.dp) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SystemPanel(
                                modifier = Modifier
                                    .width(145.dp)
                                    .fillMaxHeight()
                            )

                            CorePanel(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                response = response
                            )

                            ControlPanel(
                                modifier = Modifier
                                    .width(155.dp)
                                    .fillMaxHeight(),
                                onAction = { status = it }
                            )
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CorePanel(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                                response = response
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(125.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SystemPanel(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight()
                                )
                                ControlPanel(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(),
                                    onAction = { status = it }
                                )
                            }
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // COMMAND BOX
                Text(
                    response,
                    color = Pink,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = command,
                        onValueChange = { command = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text("SARA को कमांड दें...")
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Sentences
                        ),
                        shape = RoundedCornerShape(16.dp)
                    )

                    Spacer(Modifier.width(8.dp))

                    Button(
                        onClick = {
                            if (command.isNotBlank()) {
                                response = "आपने कहा: $command"
                                command = ""
                                status = "COMMAND RECEIVED"
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Red
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("SEND")
                    }
                }
            }
        }
    }
}

@Composable
fun SystemPanel(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(15.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                "SYSTEM INFO",
                color = Red,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            InfoLine("ASSISTANT", "SARA AI")
            InfoLine("VERSION", "1.0")
            InfoLine("MODE", "DASHBOARD")
            InfoLine("LANGUAGE", "HI / EN")
            InfoLine("STATUS", "READY")

            Divider(color = Color.DarkGray)

            Text(
                "CORE STATUS",
                color = Pink,
                fontSize = 11.sp
            )

            StatusBar("AI CORE", 0.85f)
            StatusBar("INTERFACE", 1f)
            StatusBar("VOICE", 0.25f)
        }
    }
}

@Composable
fun InfoLine(label: String, value: String) {
    Column {
        Text(label, color = Muted, fontSize = 9.sp)
        Text(
            value,
            color = White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun StatusBar(label: String, progress: Float) {
    Column {
        Text(label, color = Muted, fontSize = 9.sp)
        Spacer(Modifier.height(3.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp),
            color = Red,
            trackColor = Color.DarkGray
        )
    }
}

@Composable
fun CorePanel(
    modifier: Modifier = Modifier,
    response: String
) {
    val infinite = rememberInfiniteTransition(label = "core")

    val pulse by infinite.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1600,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF100D15)
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                val center = Offset(
                    size.width / 2,
                    size.height / 2
                )

                // BACKGROUND STARS
                for (i in 0..24) {
                    val x = (i * 73 % size.width.toInt().coerceAtLeast(1)).toFloat()
                    val y = (i * 97 % size.height.toInt().coerceAtLeast(1)).toFloat()
                    drawCircle(
                        color = Pink.copy(alpha = 0.5f),
                        radius = 2.dp.toPx(),
                        center = Offset(x, y)
                    )
                }

                // RED AI RINGS
                val base = size.minDimension * 0.17f

                for (i in 1..5) {
                    drawCircle(
                        color = Red.copy(alpha = 0.12f + i * 0.035f),
                        radius = base * i * pulse,
                        center = center,
                        style = Stroke(width = 2.dp.toPx())
                    )
                }

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFF6878),
                            Color(0xFF9C1028),
                            Color(0xFF300711)
                        ),
                        center = center,
                        radius = base * 2.5f
                    ),
                    radius = base * 1.35f,
                    center = center
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "SARA",
                    color = White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Black
                )

                Spacer(Modifier.height(8.dp))

                // TEMPORARY AVATAR PLACEHOLDER
                Box(
                    modifier = Modifier
                        .size(92.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(Pink, Color(0xFF7D1028))
                            ),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "👩🏻‍🚀",
                        fontSize = 48.sp
                    )
                }

                Spacer(Modifier.height(10.dp))

                Text(
                    "ARTIFICIAL INTELLIGENCE",
                    color = Pink,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "● CORE ACTIVE",
                    color = Color(0xFF63E6A5),
                    fontSize = 11.sp
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    response,
                    color = White,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun ControlPanel(
    modifier: Modifier = Modifier,
    onAction: (String) -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(15.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text(
                "CONTROL CENTER",
                color = Red,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "ASSISTANT STATUS",
                color = Muted,
                fontSize = 9.sp
            )

            Text(
                "READY TO ASSIST",
                color = Color(0xFF63E6A5),
                fontSize = 11.sp
            )

            Divider(color = Color.DarkGray)

            Text(
                "QUICK ACTIONS",
                color = Pink,
                fontSize = 10.sp
            )

            ActionButton("SYSTEM CHECK") {
                onAction("SYSTEM CHECK")
            }

            ActionButton("AI STATUS") {
                onAction("AI STATUS")
            }

            ActionButton("HELP") {
                onAction("HELP")
            }
        }
    }
}

@Composable
fun ActionButton(
    label: String,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(36.dp),
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(4.dp)
    ) {
        Text(
            label,
            fontSize = 9.sp,
            color = White
        )
    }
}
