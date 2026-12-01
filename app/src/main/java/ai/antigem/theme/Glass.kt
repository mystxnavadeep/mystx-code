package ai.antigem.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * mystxcode iOS-inspired Glassmorphism design tokens and reusable modifiers.
 * Keeps all layouts lightweight and compatible with API 24+ while delivering
 * translucent layered surfaces and crisp specular hairline borders.
 */
object MystxGlass {
    val CardRadius: Dp = 18.dp
    val PillRadius: Dp = 999.dp

    @Composable
    fun cardFill(isDark: Boolean = isAppInDarkTheme()): Color {
        val base = AppColors.card
        return if (isDark) base.copy(alpha = 0.78f) else base.copy(alpha = 0.86f)
    }

    @Composable
    fun elevatedFill(isDark: Boolean = isAppInDarkTheme()): Color {
        val base = MaterialTheme.colorScheme.surfaceVariant
        return if (isDark) base.copy(alpha = 0.62f) else base.copy(alpha = 0.72f)
    }

    @Composable
    fun borderBrush(isDark: Boolean = isAppInDarkTheme()): Brush {
        return if (isDark) {
            Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.22f),
                    Color(0xFF38BDF8).copy(alpha = 0.14f),
                    Color.White.copy(alpha = 0.06f)
                )
            )
        } else {
            Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.90f),
                    Color(0xFF0284C7).copy(alpha = 0.14f),
                    Color(0xFF0F172A).copy(alpha = 0.08f)
                )
            )
        }
    }

    @Composable
    fun cardBorder(isDark: Boolean = isAppInDarkTheme()): BorderStroke {
        return BorderStroke(
            width = 0.9.dp,
            brush = borderBrush(isDark)
        )
    }

    @Composable
    fun surfaceGradient(isDark: Boolean = isAppInDarkTheme()): Brush {
        val fill = cardFill(isDark)
        return if (isDark) {
            Brush.verticalGradient(
                colors = listOf(
                    fill.copy(alpha = 0.86f),
                    fill.copy(alpha = 0.68f)
                )
            )
        } else {
            Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.92f),
                    fill.copy(alpha = 0.78f)
                )
            )
        }
    }
}

@Composable
fun Modifier.glassSurface(
    shape: Shape = RoundedCornerShape(MystxGlass.CardRadius),
    isDark: Boolean = isAppInDarkTheme()
): Modifier = this
    .clip(shape)
    .background(MystxGlass.surfaceGradient(isDark), shape)
    .border(MystxGlass.cardBorder(isDark), shape)

@Composable
fun Modifier.glassPill(
    isDark: Boolean = isAppInDarkTheme()
): Modifier = glassSurface(shape = RoundedCornerShape(MystxGlass.PillRadius), isDark = isDark)

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(MystxGlass.CardRadius),
    isDark: Boolean = isAppInDarkTheme(),
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = MystxGlass.cardFill(isDark)),
        border = MystxGlass.cardBorder(isDark),
        content = { content() }
    )
}
