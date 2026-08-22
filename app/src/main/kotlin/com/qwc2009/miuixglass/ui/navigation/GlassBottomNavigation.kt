package com.qwc2009.miuixglass.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.FloatingNavigationBar
import top.yukonga.miuix.kmp.basic.FloatingNavigationBarItem

@Composable
fun GlassFloatingNavigationBar(
    selectedIndex: Int,
    items: List<String>,
    icons: List<ImageVector>,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    FloatingNavigationBar(
        modifier = modifier.padding(horizontal = 24.dp, vertical = 12.dp),
        color = Color.White.copy(alpha = 0.72f),
        cornerRadius = 32.dp,
        shadowElevation = 8.dp,
        defaultWindowInsetsPadding = true
    ) {
        items.forEachIndexed { index, label ->
            FloatingNavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onSelected(index) },
                icon = icons[index],
                label = label
            )
        }
    }
}
