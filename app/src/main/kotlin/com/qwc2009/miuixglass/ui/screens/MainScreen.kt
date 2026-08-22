package com.qwc2009.miuixglass.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.qwc2009.miuixglass.ui.navigation.GlassFloatingNavigationBar
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Home
import top.yukonga.miuix.kmp.icon.extended.MoreCircle
import top.yukonga.miuix.kmp.icon.extended.Settings

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val labels = listOf("首页", "工具", "设置")
    val icons = listOf(
        MiuixIcons.Home,
        MiuixIcons.MoreCircle,
        MiuixIcons.Settings
    )

    Scaffold(
        bottomBar = {
            GlassFloatingNavigationBar(
                selectedIndex = selectedTab,
                items = labels,
                icons = icons,
                onSelected = { selectedTab = it }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> ToolsScreen()
                else -> SettingsScreen()
            }
        }
    }
}
