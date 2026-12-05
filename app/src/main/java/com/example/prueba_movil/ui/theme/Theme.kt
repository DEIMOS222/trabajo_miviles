package com.example.prueba_movil.ui.theme
<<<<<<< HEAD
=======

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
<<<<<<< HEAD
=======

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)
<<<<<<< HEAD
=======

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
<<<<<<< HEAD
=======

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)
<<<<<<< HEAD
=======

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
@Composable
fun Prueba_movilTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
<<<<<<< HEAD
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
=======

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

>>>>>>> 2b6da1fc7c07582cda9fe84a86deba385b970b23
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}