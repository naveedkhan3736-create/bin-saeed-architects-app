package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ArchCharcoal
import com.example.ui.theme.ArchGold

@Composable
fun BinSaeedLogo(
    modifier: Modifier = Modifier,
    size: Dp = 100.dp,
    showText: Boolean = true
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo Pictogram drawn dynamically with high-precision vector Canvas
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height

            // Calculate anchor proportions
            val groundY = h * 0.9f
            val spacing = w * 0.05f
            val pillarWidth = w * 0.11f

            // Positions of 4 pillars along X-axis
            // We want them centered
            // Total width of pillars = 4 * pillarWidth + 3 * spacing
            val totalPillarWidth = 4 * pillarWidth + 3 * spacing
            val startX = (w - totalPillarWidth) / 2f

            // First Pillar (Gold/Beige, 短, left flare)
            val p1Left = startX
            val p1Right = p1Left + pillarWidth
            val p1Top = h * 0.35f
            val p1Path = Path().apply {
                moveTo(p1Right, groundY)
                lineTo(p1Right, p1Top)
                lineTo(p1Left, p1Top + h * 0.08f) // elegant decline
                lineTo(p1Left, groundY - h * 0.08f)
                // Angled flare footing to the left
                quadraticTo(
                    p1Left - w * 0.2f, groundY,
                    p1Left - w * 0.25f, groundY
                )
                close()
            }
            drawPath(p1Path, color = ArchGold)

            // Second Pillar (Gold/Beige, 稍长)
            val p2Left = p1Right + spacing
            val p2Right = p2Left + pillarWidth
            val p2Top = h * 0.15f
            val p2Path = Path().apply {
                moveTo(p2Left, groundY)
                lineTo(p2Left, p2Top + h * 0.07f)
                lineTo(p2Right, p2Top)
                lineTo(p2Right, groundY)
                close()
            }
            drawPath(p2Path, color = ArchGold)

            // Third Pillar (Charcoal/Dark Gray, 最长)
            val p3Left = p2Right + spacing
            val p3Right = p3Left + pillarWidth
            val p3Top = h * 0.25f
            val p3Path = Path().apply {
                moveTo(p3Left, groundY)
                lineTo(p3Left, p3Top)
                lineTo(p3Right, p3Top + h * 0.05f)
                lineTo(p3Right, groundY)
                close()
            }
            drawPath(p3Path, color = ArchCharcoal)

            // Fourth Pillar (Charcoal/Dark Gray, medium-short, right flare)
            val p4Left = p3Right + spacing
            val p4Right = p4Left + pillarWidth
            val p4Top = h * 0.42f
            val p4Path = Path().apply {
                moveTo(p4Left, groundY)
                lineTo(p4Left, p4Top)
                lineTo(p4Right, p4Top + h * 0.07f)
                lineTo(p4Right, groundY - h * 0.05f)
                // Angled flare footing to the right
                quadraticTo(
                    p4Right + w * 0.15f, groundY,
                    p4Right + w * 0.22f, groundY
                )
                close()
            }
            drawPath(p4Path, color = ArchCharcoal)
        }

        if (showText) {
            Spacer(modifier = Modifier.height(10.dp))
            
            // "BIN SAEED"
            Text(
                text = "BIN SAEED",
                color = ArchCharcoal,
                fontSize = (size.value * 0.18f).sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = 1.sp,
                lineHeight = (size.value * 0.22f).sp
            )
            
            Spacer(modifier = Modifier.height(2.dp))
            
            // Thin elegant golden text: "ARCHITECTURAL DESIGN" bounded by gold rules
            Row(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 0.8.dp,
                    color = ArchGold
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "ARCHITECTURAL DESIGN",
                    color = ArchGold,
                    fontSize = (size.value * 0.075f).sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.SansSerif,
                    letterSpacing = 1.8.sp
                )
                Spacer(modifier = Modifier.width(6.dp))
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    thickness = 0.8.dp,
                    color = ArchGold
                )
            }
        }
    }
}
