package com.alistrader.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF08111F)
private val Panel = Color(0xFF111E30)
private val Green = Color(0xFF35D0A0)
private val Red = Color(0xFFFF667A)
private val Muted = Color(0xFF91A2B8)
private val White = Color(0xFFF2F6FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AlisTraderApp() }
    }
}

@Composable
fun AlisTraderApp() {
    var symbol by remember { mutableStateOf("EUR/USD") }
    var timeframe by remember { mutableStateOf("15m") }
    var selectedTab by remember { mutableStateOf("Gráfico") }
    val symbols = listOf("EUR/USD", "BTC/USDT", "XAU/USD", "NASDAQ", "SPX")
    val frames = listOf("1m", "5m", "15m", "1H", "4H", "1D")

    MaterialTheme(colorScheme = darkColorScheme(
        background = Navy, surface = Panel, primary = Green,
        onBackground = White, onSurface = White
    )) {
        Column(
            Modifier.fillMaxSize().background(Navy).statusBarsPadding()
                .navigationBarsPadding().padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("ALIS TRADER", color = White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    Text("SMART MONEY  •  ICT + SMC", color = Muted, fontSize = 10.sp)
                }
                Surface(color = Color(0xFF173A36), shape = RoundedCornerShape(20.dp)) {
                    Text("PROTOTIPO 0.1", color = Green, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), fontSize = 10.sp)
                }
            }
            Spacer(Modifier.height(18.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                symbols.forEach { item ->
                    FilterChip(selected = symbol == item, onClick = { symbol = item }, label = { Text(item) })
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(symbol, color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("DATOS SIMULADOS", color = Color(0xFFFFC66D), fontSize = 9.sp, fontWeight = FontWeight.Bold)
            }
            Text("Precio ilustrativo · Sin conexión a mercado", color = Muted, fontSize = 11.sp)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                frames.forEach { frame ->
                    FilterChip(selected = timeframe == frame, onClick = { timeframe = frame }, label = { Text(frame) })
                }
            }
            Spacer(Modifier.height(12.dp))
            Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Gráfico de velas", color = White, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                        Text(timeframe, color = Green, fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    CandlestickPlaceholder(Modifier.fillMaxWidth().height(190.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        LegendDot(Green, "Bullish OB")
                        LegendDot(Red, "Bearish OB")
                        LegendDot(Color(0xFF6C8CFF), "FVG")
                    }
                }
            }
            Spacer(Modifier.height(14.dp))
            Text("ORDER BLOCKS DETECTADOS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            BlockCard("BULLISH ORDER BLOCK", "1.08250 – 1.08320", "24", "3", "Activo", Green)
            Spacer(Modifier.height(8.dp))
            BlockCard("BEARISH ORDER BLOCK", "1.08610 – 1.08680", "11", "1", "Activo", Red)
            Spacer(Modifier.height(12.dp))
            Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("REGLAS DEL MOTOR", color = White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("BOS / CHoCH + desplazamiento + FVG", color = Muted, fontSize = 11.sp)
                    Text("Mitigación al 50% · Alertas en todas las temporalidades", color = Muted, fontSize = 11.sp)
                    Text("Vela actual: --:-- restante (reloj pendiente de datos reales)", color = Green, fontSize = 11.sp)
                }
            }
            Spacer(Modifier.weight(1f))
            NavigationBar(containerColor = Panel, contentColor = White, tonalElevation = 0.dp) {
                listOf("Gráfico", "Alertas", "Mercados", "Ajustes").forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { },
                        label = { Text(tab, fontSize = 10.sp) }
                    )
                }
            }
        }
    }
}

@Composable
fun BlockCard(title: String, range: String, age: String, touches: String, status: String, accent: Color) {
    Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, color = accent, fontWeight = FontWeight.Bold, fontSize = 10.sp, modifier = Modifier.weight(1f))
                Text(status.uppercase(), color = accent, fontSize = 9.sp)
            }
            Spacer(Modifier.height(5.dp))
            Text(range, color = White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(5.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                Text("Velas desde creación: $age", color = Muted, fontSize = 10.sp)
                Text("Contactos: $touches", color = Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(7.dp).background(color, RoundedCornerShape(50)))
        Spacer(Modifier.width(4.dp))
        Text(label, color = Muted, fontSize = 9.sp)
    }
}

@Composable
fun CandlestickPlaceholder(modifier: Modifier = Modifier) {
    Canvas(modifier.background(Color(0xFF0B1727), RoundedCornerShape(10.dp)).padding(6.dp)) {
        val candles = listOf(
            0.35f,0.42f,0.39f,0.50f,0.46f,0.58f,0.54f,0.48f,0.62f,0.67f,
            0.59f,0.72f,0.65f,0.76f,0.70f,0.61f,0.55f,0.64f,0.73f,0.68f
        )
        val w = size.width / (candles.size + 1)
        // Zonas visuales ilustrativas, no señales calculadas.
        drawRect(Color(0x3335D0A0), Offset(0f, size.height*0.57f), androidx.compose.ui.geometry.Size(size.width, size.height*0.13f))
        drawRect(Color(0x33FF667A), Offset(0f, size.height*0.22f), androidx.compose.ui.geometry.Size(size.width, size.height*0.12f))
        candles.forEachIndexed { i, close ->
            val prev = if (i == 0) close - 0.04f else candles[i-1]
            val x = (i+1) * w
            val top = minOf(close, prev) * size.height
            val bottom = maxOf(close, prev) * size.height
            val color = if (close < prev) Red else Green
            drawLine(color, Offset(x, top-size.height*0.08f), Offset(x, bottom+size.height*0.08f), strokeWidth = 2.dp.toPx())
            drawRect(color, Offset(x-w*0.28f, top), androidx.compose.ui.geometry.Size(w*0.56f, maxOf(5.dp.toPx(), bottom-top)))
        }
    }
}
