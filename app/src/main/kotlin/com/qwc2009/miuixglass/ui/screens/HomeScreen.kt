package com.qwc2009.miuixglass.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qwc2009.miuixglass.ui.glass.GlassCard
import com.qwc2009.miuixglass.ui.glass.LiquidGlassSurface
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun HomeScreen() {
    val colors = MiuixTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        LiquidGlassSurface {
            Text(
                text = "欢迎回来 👋",
                color = Color(0xFF1F2937),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "今天也保持清爽。",
                color = Color(0xFF1F2937).copy(alpha = 0.70f),
                fontSize = 16.sp
            )
        }

        GlassCard {
            Text(
                text = "快捷笔记",
                color = colors.primary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "记录一闪而过的想法。",
                color = colors.onSurface.copy(alpha = 0.66f),
                fontSize = 14.sp
            )
        }

        GlassCard {
            Text(
                text = "专注计时",
                color = colors.primary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "进入一段不被打扰的时间。",
                color = colors.onSurface.copy(alpha = 0.66f),
                fontSize = 14.sp
            )
        }

        GlassCard {
            Text(
                text = "设备状态",
                color = colors.primary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "查看存储、电量与运行概况。",
                color = colors.onSurface.copy(alpha = 0.66f),
                fontSize = 14.sp
            )
        }
    }
}
