package dev.pranav.reef.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.pranav.reef.R

/**
 * Mood of the study pet. The placeholder pet changes its face with it.
 */
enum class PetMood { IDLE, FOCUSED, PAUSED, BREAK }

/**
 * Placeholder study pet. It is drawn in code, so it needs no image file.
 * Replace this composable when the real pet art is ready.
 */
@Composable
fun PlaceholderPet(
    mood: PetMood,
    modifier: Modifier = Modifier,
    size: Dp = 96.dp
) {
    val colors = MaterialTheme.colorScheme
    val bodyColor = colors.primaryContainer
    val faceColor = colors.onPrimaryContainer
    val leafColor = colors.tertiary
    val blushColor = colors.tertiary.copy(alpha = 0.45f)
    val bellyColor = colors.surface.copy(alpha = 0.65f)

    val transition = rememberInfiniteTransition(label = "pet_bob")
    val bob by transition.animateFloat(
        initialValue = 0f,
        targetValue = -5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pet_bob_offset"
    )

    Canvas(
        modifier = modifier
            .size(size)
            .graphicsLayer { translationY = bob.dp.toPx() }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        // Soft ground shadow
        drawOval(
            color = faceColor.copy(alpha = 0.08f),
            topLeft = Offset(w * 0.24f, h * 0.86f),
            size = Size(w * 0.52f, h * 0.09f)
        )

        // Sprout leaves
        rotate(-28f, pivot = Offset(cx, h * 0.28f)) {
            drawOval(
                color = leafColor,
                topLeft = Offset(cx - w * 0.20f, h * 0.10f),
                size = Size(w * 0.18f, h * 0.10f)
            )
        }
        rotate(28f, pivot = Offset(cx, h * 0.28f)) {
            drawOval(
                color = leafColor,
                topLeft = Offset(cx + w * 0.02f, h * 0.10f),
                size = Size(w * 0.18f, h * 0.10f)
            )
        }
        drawLine(
            color = faceColor.copy(alpha = 0.7f),
            start = Offset(cx, h * 0.26f),
            end = Offset(cx, h * 0.34f),
            strokeWidth = w * 0.025f,
            cap = StrokeCap.Round
        )

        // Body and belly
        drawCircle(color = bodyColor, radius = w * 0.34f, center = Offset(cx, h * 0.58f))
        drawOval(
            color = bellyColor,
            topLeft = Offset(cx - w * 0.20f, h * 0.58f),
            size = Size(w * 0.40f, h * 0.26f)
        )

        // Eyes
        val eyeY = h * 0.55f
        val eyeOffset = w * 0.12f
        val eyeRadius = w * 0.035f
        when (mood) {
            PetMood.IDLE, PetMood.FOCUSED -> {
                drawCircle(faceColor, eyeRadius, Offset(cx - eyeOffset, eyeY))
                drawCircle(faceColor, eyeRadius, Offset(cx + eyeOffset, eyeY))
                drawCircle(
                    Color.White.copy(alpha = 0.85f),
                    eyeRadius * 0.35f,
                    Offset(cx - eyeOffset - eyeRadius * 0.3f, eyeY - eyeRadius * 0.35f)
                )
                drawCircle(
                    Color.White.copy(alpha = 0.85f),
                    eyeRadius * 0.35f,
                    Offset(cx + eyeOffset - eyeRadius * 0.3f, eyeY - eyeRadius * 0.35f)
                )
            }

            PetMood.PAUSED -> {
                drawLine(
                    color = faceColor,
                    start = Offset(cx - eyeOffset - w * 0.045f, eyeY),
                    end = Offset(cx - eyeOffset + w * 0.045f, eyeY),
                    strokeWidth = w * 0.03f,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = faceColor,
                    start = Offset(cx + eyeOffset - w * 0.045f, eyeY),
                    end = Offset(cx + eyeOffset + w * 0.045f, eyeY),
                    strokeWidth = w * 0.03f,
                    cap = StrokeCap.Round
                )
            }

            PetMood.BREAK -> {
                drawArc(
                    color = faceColor,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx - eyeOffset - w * 0.05f, eyeY - h * 0.03f),
                    size = Size(w * 0.10f, h * 0.08f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
                drawArc(
                    color = faceColor,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx + eyeOffset - w * 0.05f, eyeY - h * 0.03f),
                    size = Size(w * 0.10f, h * 0.08f),
                    style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                )
            }
        }

        // Blush
        drawCircle(blushColor, w * 0.035f, Offset(cx - w * 0.21f, h * 0.64f))
        drawCircle(blushColor, w * 0.035f, Offset(cx + w * 0.21f, h * 0.64f))

        // Mouth
        if (mood == PetMood.FOCUSED) {
            drawLine(
                color = faceColor.copy(alpha = 0.8f),
                start = Offset(cx - w * 0.04f, h * 0.645f),
                end = Offset(cx + w * 0.04f, h * 0.645f),
                strokeWidth = w * 0.022f,
                cap = StrokeCap.Round
            )
        } else {
            drawArc(
                color = faceColor.copy(alpha = 0.8f),
                startAngle = 20f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(cx - w * 0.055f, h * 0.60f),
                size = Size(w * 0.11f, h * 0.08f),
                style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
            )
        }
    }
}

/**
 * Home card that shows the study pet and its current mood.
 */
@Composable
fun StudyPetCard(
    mood: PetMood,
    modifier: Modifier = Modifier
) {
    val messageRes = when (mood) {
        PetMood.FOCUSED -> R.string.pet_focused
        PetMood.PAUSED -> R.string.pet_paused
        PetMood.BREAK -> R.string.pet_break
        PetMood.IDLE -> R.string.pet_idle
    }
    val statusRes = when (mood) {
        PetMood.FOCUSED -> R.string.pet_status_focusing
        PetMood.PAUSED -> R.string.pet_status_paused
        PetMood.BREAK -> R.string.pet_status_break
        PetMood.IDLE -> R.string.pet_status_ready
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlaceholderPet(mood = mood, size = 88.dp)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = stringResource(R.string.pet_name),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = Typography.Heading
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(messageRes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = stringResource(statusRes),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
