package ir.samyar.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090909)
private val Red = Color(0xFFD71920)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SamyarHome() }
    }
}

@Composable
fun SamyarHome() {
    MaterialTheme(colorScheme = darkColorScheme(primary = Red, background = Ink, surface = Color(0xFF171717))) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(R.drawable.samyar_wallpaper),
                contentDescription = "تصویر زمینه سامیار وی‌پی‌ان",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        0f to Color.Black.copy(alpha = 0.72f),
                        0.38f to Color.Black.copy(alpha = 0.38f),
                        1f to Color.Black.copy(alpha = 0.94f)
                    )
                )
            )
            Column(
                modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 22.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(62.dp).background(Red, CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Security, contentDescription = null, tint = Color.White, modifier = Modifier.size(36.dp))
                    }
                    Spacer(Modifier.height(10.dp))
                    Text("سامیار وی‌پی‌ان", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black)
                    Text("SAMYAR VPN", color = Color(0xFFFF7777), fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Spacer(Modifier.height(10.dp))
                    Surface(color = Color.Black.copy(alpha = 0.58f), shape = RoundedCornerShape(50)) {
                        Text("🔴  پرسپولیس   •   🦁 ایران آزاد", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
                    }
                }

                Surface(
                    color = Color(0xE6101010),
                    shape = RoundedCornerShape(26.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Red.copy(alpha = 0.75f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFFFF7777), modifier = Modifier.size(30.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("وضعیت اتصال", color = Color.LightGray, fontSize = 13.sp)
                        Text("سرور هنوز راه‌اندازی نشده", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { /* فعال‌سازی پس از راه‌اندازی سرور و پیوند موتور WireGuard */ },
                            enabled = false,
                            colors = ButtonDefaults.buttonColors(disabledContainerColor = Red, disabledContentColor = Color.White),
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) { Text("اتصال به‌زودی", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                        Spacer(Modifier.height(10.dp))
                        Text("این نسخه هنوز تونل اینترنتی ایجاد نمی‌کند.", color = Color(0xFFFFB4B4), fontSize = 11.sp, textAlign = TextAlign.Center)
                    }
                }

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Feature(Icons.Default.Security, "امنیت")
                    Feature(Icons.Default.Speed, "سرعت")
                    Feature(Icons.Default.Public, "دسترسی جهانی")
                }
                Text("ساخته‌شده با عشق برای سامیار ❤️", color = Color.White.copy(alpha = 0.82f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun Feature(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = null, tint = Color(0xFFFF7777), modifier = Modifier.size(23.dp))
        Spacer(Modifier.height(4.dp))
        Text(label, color = Color.White, fontSize = 11.sp)
    }
}
