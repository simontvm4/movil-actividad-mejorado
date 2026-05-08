package com.example.myapplication5

import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.myapplication5.ui.theme.MyApplication5Theme

// Paleta de colores
val ColorFondo      = Color(0xFF0D0D0D)
val ColorSuperficie = Color(0xFF1A1A2E)
val ColorPrimario   = Color(0xFFE94560)
val ColorSecundario = Color(0xFF16213E)
val ColorTexto      = Color(0xFFF0F0F0)
val ColorMuted      = Color(0xFF9E9E9E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication5Theme {
                var pantalla by remember { mutableStateOf("login") }
                Box(modifier = Modifier.fillMaxSize().background(ColorFondo)) {
                    when (pantalla) {
                        "login"    -> LoginScreen(onLoginSuccess = { pantalla = "registro" })
                        "registro" -> RegistroScreen(
                            onLogout   = { pantalla = "login" },
                            onIrAGalla = { pantalla = "galla" }
                        )
                        "galla"    -> GallaScreen(onBack = { pantalla = "registro" })
                    }
                }
            }
        }
    }
}

// ── 1. PANTALLA LOGIN ────────────────────────────────────────────────────────
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var usuario  by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje  by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorFondo)
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "✦ LUXE",
            fontSize      = 42.sp,
            fontWeight    = FontWeight.Black,
            color         = ColorPrimario,
            letterSpacing = 6.sp
        )
        Text(
            "Perfumería de Autor",
            fontSize      = 13.sp,
            color         = ColorMuted,
            letterSpacing = 3.sp,
            modifier      = Modifier.padding(top = 4.dp, bottom = 40.dp)
        )

        OutlinedTextField(
            value         = usuario,
            onValueChange = { usuario = it },
            label         = { Text("Usuario", color = ColorMuted) },
            singleLine    = true,
            modifier      = Modifier.fillMaxWidth(),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = ColorPrimario,
                unfocusedBorderColor = Color(0xFF333355),
                focusedTextColor     = ColorTexto,
                unfocusedTextColor   = ColorTexto,
                cursorColor          = ColorPrimario
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value                  = password,
            onValueChange          = { password = it },
            label                  = { Text("Contraseña", color = ColorMuted) },
            singleLine             = true,
            visualTransformation   = PasswordVisualTransformation(),
            modifier               = Modifier.fillMaxWidth(),
            colors                 = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = ColorPrimario,
                unfocusedBorderColor = Color(0xFF333355),
                focusedTextColor     = ColorTexto,
                unfocusedTextColor   = ColorTexto,
                cursorColor          = ColorPrimario
            ),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                if (usuario.trim() == "admin" && password.trim() == "1234") {
                    onLoginSuccess()
                } else {
                    mensaje = "❌ Credenciales incorrectas"
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors   = ButtonDefaults.buttonColors(containerColor = ColorPrimario),
            shape    = RoundedCornerShape(12.dp)
        ) {
            Text("ENTRAR", fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        }

        if (mensaje.isNotEmpty()) {
            Text(
                mensaje,
                color    = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 16.dp),
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(32.dp))
        Text("usuario: admin  |  contraseña: 1234", color = ColorMuted, fontSize = 11.sp)
    }
}

// ── 2. PANTALLA REGISTRO ─────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(onLogout: () -> Unit, onIrAGalla: () -> Unit) {
    var nombre    by remember { mutableStateOf("") }
    var sexo      by remember { mutableStateOf("Masculino") }
    var resultado by remember { mutableStateOf("") }

    LazyColumn(
        modifier            = Modifier
            .fillMaxSize()
            .background(ColorFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(Modifier.height(48.dp))
            Text("Registro", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ColorTexto)
            Text(
                "Completa tus datos para continuar",
                color    = ColorMuted,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
            )
        }

        item {
            OutlinedTextField(
                value         = nombre,
                onValueChange = { nombre = it },
                label         = { Text("Nombre completo", color = ColorMuted) },
                modifier      = Modifier.fillMaxWidth(),
                singleLine    = true,
                colors        = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor   = ColorPrimario,
                    unfocusedBorderColor = Color(0xFF333355),
                    focusedTextColor     = ColorTexto,
                    unfocusedTextColor   = ColorTexto,
                    cursorColor          = ColorPrimario
                ),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(Modifier.height(20.dp))
        }

        item {
            Card(
                colors   = CardDefaults.cardColors(containerColor = ColorSecundario),
                shape    = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Género", color = ColorMuted, fontSize = 12.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = sexo == "Masculino",
                            onClick  = { sexo = "Masculino" },
                            colors   = RadioButtonDefaults.colors(selectedColor = ColorPrimario)
                        )
                        Text("Masculino", color = ColorTexto)
                        Spacer(Modifier.width(24.dp))
                        RadioButton(
                            selected = sexo == "Femenino",
                            onClick  = { sexo = "Femenino" },
                            colors   = RadioButtonDefaults.colors(selectedColor = ColorPrimario)
                        )
                        Text("Femenino", color = ColorTexto)
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }

        item {
            Button(
                onClick  = { onIrAGalla() },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = ColorPrimario),
                shape    = RoundedCornerShape(12.dp)
            ) {
                Text("VER COLECCIÓN  →", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
            Spacer(Modifier.height(12.dp))
        }

        item {
            OutlinedButton(
                onClick  = { resultado = "✔ Registrado: $nombre ($sexo)" },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors   = ButtonDefaults.outlinedButtonColors(contentColor = ColorTexto),
                border   = BorderStroke(1.dp, ColorPrimario),
                shape    = RoundedCornerShape(12.dp)
            ) {
                Text("GUARDAR REGISTRO", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
        }

        if (resultado.isNotEmpty()) {
            item {
                Spacer(Modifier.height(16.dp))
                Card(
                    colors   = CardDefaults.cardColors(containerColor = Color(0xFF1B3A1B)),
                    shape    = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        resultado,
                        modifier   = Modifier.padding(16.dp),
                        color      = Color(0xFF81C784),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        item {
            Spacer(Modifier.height(24.dp))
            TextButton(onClick = onLogout) {
                Text("Cerrar sesión", color = ColorMuted, fontSize = 12.sp)
            }
        }
    }
}

// ── 3. PANTALLA GALLA ────────────────────────────────────────────────────────
@Composable
fun GallaScreen(modifier: Modifier = Modifier, onBack: () -> Unit) {
    var showPopup by remember { mutableStateOf(false) }

    val imagenesBanner = listOf(
        R.drawable.perfumes_chanel,
        R.drawable.perfumes_foto_muchos
    )
    val pagerState = rememberPagerState(pageCount = { imagenesBanner.size })

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ColorFondo)
    ) {
        // Banner deslizable
        Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
            HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter            = painterResource(id = imagenesBanner[page]),
                        contentDescription = "Banner perfume",
                        modifier           = Modifier.fillMaxSize(),
                        contentScale       = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, ColorFondo)
                                )
                            )
                    )
                    Row(
                        modifier              = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        imagenesBanner.forEachIndexed { i, _ ->
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 3.dp)
                                    .size(if (i == pagerState.currentPage) 20.dp else 6.dp, 6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(
                                        if (i == pagerState.currentPage) ColorPrimario
                                        else ColorMuted.copy(alpha = 0.5f)
                                    )
                            )
                        }
                    }
                }
            }
        }

        // Contenido con scroll
        LazyColumn(
            modifier            = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Spacer(Modifier.height(16.dp))
                Text(
                    "El Arte del Oud",
                    fontSize   = 24.sp,
                    fontWeight = FontWeight.Black,
                    color      = ColorTexto
                )
                Text(
                    "Fragancias que cuentan historias",
                    color    = ColorPrimario,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                )
            }

            // Video YouTube
            item {
                Card(
                    shape    = RoundedCornerShape(16.dp),
                    colors   = CardDefaults.cardColors(containerColor = Color.Black),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AndroidView(
                        factory = { context ->
                            WebView(context).apply {
                                layoutParams = ViewGroup.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT
                                )
                                settings.javaScriptEnabled               = true
                                settings.domStorageEnabled               = true
                                settings.loadWithOverviewMode            = true
                                settings.useWideViewPort                 = true
                                settings.mediaPlaybackRequiresUserGesture = false
                                webViewClient   = WebViewClient()
                                webChromeClient = WebChromeClient()
                                loadUrl("https://www.youtube.com/embed/UKbC5g_bGpE")
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )
                }
                Spacer(Modifier.height(16.dp))
            }

            // Descripción
            item {
                Card(
                    colors   = CardDefaults.cardColors(containerColor = ColorSecundario),
                    shape    = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "Sobre esta selección",
                            color      = ColorPrimario,
                            fontSize   = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "El Oud, conocido como el 'oro líquido de Oriente', es la resina más " +
                            "codiciada de la perfumería árabe. En este video descubrirás los 10 perfumes " +
                            "árabes más icónicos del momento: desde la intensidad ahumada del Bakhoor " +
                            "hasta la frescura especiada del Amouage. Una guía esencial para coleccionistas " +
                            "y entusiastas que buscan fragancias con personalidad y proyección excepcional.",
                            color      = ColorTexto,
                            fontSize   = 14.sp,
                            lineHeight = 22.sp
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            item {
                Button(
                    onClick  = { showPopup = true },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors   = ButtonDefaults.buttonColors(containerColor = ColorPrimario),
                    shape    = RoundedCornerShape(12.dp)
                ) {
                    Text("VER NOTAS OLFATIVAS", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(24.dp))
            }
        }

        // Footer
        Surface(color = ColorSecundario, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier          = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("© 2026 · LUXE Perfumería", color = ColorMuted, fontSize = 12.sp)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint               = ColorTexto
                    )
                }
            }
        }
    }

    // Popup notas olfativas
    if (showPopup) {
        AlertDialog(
            onDismissRequest = { showPopup = false },
            containerColor   = ColorSecundario,
            confirmButton    = {
                Button(
                    onClick = { showPopup = false },
                    colors  = ButtonDefaults.buttonColors(containerColor = ColorPrimario)
                ) { Text("Cerrar") }
            },
            title = { Text("Notas Olfativas", color = ColorTexto, fontWeight = FontWeight.Bold) },
            text  = {
                Text(
                    "Salida: Azafrán, Bergamota\n" +
                    "Corazón: Oud, Rosa de Taif, Sándalo\n" +
                    "Fondo: Ámbar, Almizcle, Vainilla oscura\n\n" +
                    "Duración estimada: 12–18 horas",
                    color      = ColorMuted,
                    lineHeight = 22.sp
                )
            }
        )
    }
}
