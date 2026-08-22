package com.qwc2009.miuixglass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.qwc2009.miuixglass.ui.screens.MainScreen
import com.qwc2009.miuixglass.ui.theme.MiuixGlassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiuixGlassTheme {
                MainScreen()
            }
        }
    }
}
