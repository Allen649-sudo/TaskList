package com.example.tasklist.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun SpriteAnimation(
    frames: List<Int>, // Список кадров
    frameDuration: Long = 100L, // Время одного кадра в мс
    modifier: Modifier = Modifier,
    imageSize: Int = 200, // Размер анимации
    onAnimationEnd: () -> Unit
) {
    var currentFrameIndex by remember { mutableStateOf(0) }

    // Запуск анимации при первом запуске Composable
    LaunchedEffect(Unit) {
        for (i in frames.indices) {
            currentFrameIndex = i
            delay(frameDuration)
        }
        onAnimationEnd()
    }

    // Отображаем текущий кадр
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = frames[currentFrameIndex]),
            contentDescription = "Анимация удаления",
            modifier = Modifier.size(imageSize.dp)
        )
    }
}
