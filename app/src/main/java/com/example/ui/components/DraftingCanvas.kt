package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchDivider
import com.example.ui.theme.ArchGold
import com.example.ui.theme.ArchGoldLight
import com.example.ui.theme.ArchMuted

@Composable
fun DraftingCanvas(
    modifier: Modifier = Modifier,
    playAnimation: Boolean = true
) {
    // Reveal animation of blueprint lines
    val outlineProgress = remember { Animatable(0f) }
    val detailProgress = remember { Animatable(0f) }

    LaunchedEffect(playAnimation) {
        if (playAnimation) {
            outlineProgress.animateTo(1f, animationSpec = tween(1800))
            detailProgress.animateTo(1f, animationSpec = tween(1200))
        } else {
            outlineProgress.snapTo(1f)
            detailProgress.snapTo(1f)
        }
    }

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // 1. Draw Technical Grid Lines (representing drafting blue-print coordinates)
            val gridSpacing = 40f
            val gridColor = ArchDivider.copy(alpha = 0.5f)
            val dashPattern = PathEffect.dashPathEffect(floatArrayOf(4f, 8f), 0f)

            // Horizontal Grid Lines
            var y = 0f
            while (y < h) {
                drawLine(
                    color = gridColor,
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1f,
                    pathEffect = dashPattern
                )
                y += gridSpacing
            }

            // Vertical Grid Lines
            var x = 0f
            while (x < w) {
                drawLine(
                    color = gridColor,
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = 1f,
                    pathEffect = dashPattern
                )
                x += gridSpacing
            }

            // Draw technical drafting details (circles, angle line measurements)
            val tColor = ArchMuted.copy(alpha = 0.35f)
            drawCircle(
                color = tColor,
                center = Offset(w * 0.15f, h * 0.3f),
                radius = 60f,
                style = Stroke(width = 1f)
            )
            drawCircle(
                color = tColor,
                center = Offset(w * 0.15f, h * 0.3f),
                radius = h * 0.1f,
                style = Stroke(width = 1f, pathEffect = dashPattern)
            )
            drawLine(
                color = tColor,
                start = Offset(w * 0.05f, h * 0.3f),
                end = Offset(w * 0.32f, h * 0.3f),
                strokeWidth = 1f
            )

            // Blueprint elevation of modern villa
            // Define points relatively to scale beautifully
            val groundY = h * 0.82f
            val mainHeight = h * 0.5f
            val villaWidth = w * 0.65f
            val startVillaX = (w - villaWidth) / 2f + w * 0.05f

            // Frame 1: Left tall block
            val fbLeft = startVillaX
            val fbWidth = villaWidth * 0.42f
            val fbRight = fbLeft + fbWidth
            val fbTop = groundY - mainHeight

            // Frame 2: Right wide low block
            val sbLeft = fbRight
            val sbWidth = villaWidth * 0.58f
            val sbRight = sbLeft + sbWidth
            val sbTop = groundY - mainHeight * 0.62f

            // Draw Ground reference lines
            drawLine(
                color = ArchCharcoal,
                start = Offset(x = 0f, y = groundY),
                end = Offset(x = w, y = groundY),
                strokeWidth = 3f,
                cap = StrokeCap.Round
            )
            
            // Draw secondary light ground line
            drawLine(
                color = ArchDivider,
                start = Offset(x = 0f, y = groundY + 12f),
                end = Offset(x = w, y = groundY + 12f),
                strokeWidth = 1.5f
            )

            // Main Outlines path with progress sweep
            val outlinePath = Path().apply {
                // Ground junction
                moveTo(fbLeft, groundY)
                // Left vertical edge of Block 1
                lineTo(fbLeft, fbTop)
                // Top roof edge of Block 1
                lineTo(fbRight, fbTop)
                // Inner vertical dropdown to Block 2 roof
                lineTo(fbRight, sbTop)
                // Top roof edge of Block 2
                lineTo(sbRight, sbTop)
                // Right vertical edge of Block 2
                lineTo(sbRight, groundY)
            }

            // Draw primary outline
            drawPath(
                path = outlinePath,
                color = ArchCharcoal,
                style = Stroke(width = 4.5f * outlineProgress.value, cap = StrokeCap.Round)
            )

            // Overlap Highlight Design (representing Gold Glass/Cantilever structures)
            if (detailProgress.value > 0.1f) {
                // Gold cantilever balcony bounding box
                val cLeft = fbLeft + fbWidth * 0.15f
                val cTop = fbTop + mainHeight * 0.35f
                val cWidth = fbWidth * 1.08f
                val cHeight = mainHeight * 0.28f

                val cantileverPath = Path().apply {
                    moveTo(cLeft, cTop + cHeight)
                    lineTo(cLeft, cTop)
                    lineTo(cLeft + cWidth, cTop)
                    lineTo(cLeft + cWidth, cTop + cHeight)
                    close()
                }

                drawPath(
                    path = cantileverPath,
                    color = ArchGold.copy(alpha = 0.1f * detailProgress.value),
                )
                drawPath(
                    path = cantileverPath,
                    color = ArchGold,
                    style = Stroke(width = 2.5f, cap = StrokeCap.Round)
                )

                // Window panelling lines in gold cantilever
                val windowSteps = 3
                val stepW = cWidth / windowSteps
                for (i in 1 until windowSteps) {
                    drawLine(
                        color = ArchGold.copy(alpha = 0.6f),
                        start = Offset(cLeft + i * stepW, cTop),
                        end = Offset(cLeft + i * stepW, cTop + cHeight),
                        strokeWidth = 1f
                    )
                }

                // Main luxury front portal / wooden texture in block 2
                val mainDoorLeft = sbLeft + sbWidth * 0.2f
                val mainDoorWidth = sbWidth * 0.28f
                val mainDoorTop = groundY - mainHeight * 0.42f
                val mainDoorHeight = mainHeight * 0.42f

                drawRect(
                    color = ArchDivider,
                    topLeft = Offset(mainDoorLeft, mainDoorTop),
                    size = Size(mainDoorWidth, mainDoorHeight),
                )

                // Vertical louvre slats in door portal (wood elegance feel)
                val slatCount = 6
                val slatSpacing = mainDoorWidth / (slatCount + 1)
                for (i in 1..slatCount) {
                    drawLine(
                        color = ArchCharcoal.copy(alpha = 0.5f),
                        start = Offset(mainDoorLeft + i * slatSpacing, mainDoorTop),
                        end = Offset(mainDoorLeft + i * slatSpacing, groundY),
                        strokeWidth = 1.5f
                    )
                }

                // Sliding glass door in Block 2 right side
                val glassLeft = mainDoorLeft + mainDoorWidth + sbWidth * 0.1f
                val glassWidth = sbWidth * 0.35f
                val glassTop = groundY - mainHeight * 0.38f
                val glassHeight = mainHeight * 0.38f

                drawRect(
                    color = ArchGoldLight.copy(alpha = 0.12f * detailProgress.value),
                    topLeft = Offset(glassLeft, glassTop),
                    size = Size(glassWidth, glassHeight)
                )

                drawRect(
                    color = ArchCharcoal.copy(alpha = 0.6f),
                    topLeft = Offset(glassLeft, glassTop),
                    size = Size(glassWidth, glassHeight),
                    style = Stroke(width = 1.5f)
                )

                // Cross sash details for architectural glass feel
                drawLine(
                    color = ArchCharcoal.copy(alpha = 0.4f),
                    start = Offset(glassLeft + glassWidth * 0.5f, glassTop),
                    end = Offset(glassLeft + glassWidth * 0.5f, groundY),
                    strokeWidth = 1.5f
                )

                // High-level dimensional texts and blueprint arrows
                val fontScale = detailProgress.value
                val dimensionY = fbTop - 35f
                val startX = fbLeft
                val endX = sbRight

                // Tension helper design lines
                drawLine(
                    color = ArchMuted.copy(alpha = 0.4f),
                    start = Offset(startX, fbTop),
                    end = Offset(startX, dimensionY - 10f),
                    strokeWidth = 0.8f
                )
                drawLine(
                    color = ArchMuted.copy(alpha = 0.4f),
                    start = Offset(endX, sbTop),
                    end = Offset(endX, dimensionY - 10f),
                    strokeWidth = 0.8f
                )
                // Master Horizontal Dimension Line
                drawLine(
                    color = ArchGold,
                    start = Offset(startX, dimensionY),
                    end = Offset(endX, dimensionY),
                    strokeWidth = 1.2f
                )

                // Dimension tick marks
                drawLine(
                    color = ArchCharcoal,
                    start = Offset(startX - 8f, dimensionY + 8f),
                    end = Offset(startX + 8f, dimensionY - 8f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = ArchCharcoal,
                    start = Offset(endX - 8f, dimensionY + 8f),
                    end = Offset(endX + 8f, dimensionY - 8f),
                    strokeWidth = 2f
                )
            }
        }
    }
}
