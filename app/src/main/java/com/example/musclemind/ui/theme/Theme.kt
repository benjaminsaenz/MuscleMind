package com.example.musclemind.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Typography
import androidx.compose.material.Shapes
import androidx.compose.material.lightColors
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

// ----- COLORES -----
private val LightColors = lightColors(
    primary = Color(0xFF1B5E20),       // Verde principal
    primaryVariant = Color(0xFF0D3B12),
    secondary = Color(0xFF2E7D32),     // Verde secundario más vivo
    secondaryVariant = Color(0xFF1E5E24),

    background = Color(0xFFF6F7F9),    // Gris muy suave
    surface = Color(0xFFFFFFFF),

    error = Color(0xFFB00020),

    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF111111),
    onSurface = Color(0xFF111111),
    onError = Color.White
)

private val DarkColors = darkColors(
    primary = Color(0xFF66BB6A),
    primaryVariant = Color(0xFF1B5E20),
    secondary = Color(0xFF81C784),

    background = Color(0xFF0F1113),
    surface = Color(0xFF1A1C1E),

    error = Color(0xFFCF6679),

    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    onError = Color.Black
)

// ----- TIPOGRAFÍA -----
private val AppTypography = Typography(
    h5 = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    ),
    h6 = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.SemiBold
    ),
    subtitle1 = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),
    body1 = TextStyle(
        fontSize = 15.sp
    ),
    body2 = TextStyle(
        fontSize = 14.sp,
        color = Color(0xFF444444)
    ),
    button = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.Medium
    ),
    caption = TextStyle(
        fontSize = 12.sp,
        color = Color(0xFF666666)
    )
)

// ----- SHAPES -----
private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp)
)

// ----- THEME GENERAL -----
@Composable
fun MuscleMindTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
){
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colors = colors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
