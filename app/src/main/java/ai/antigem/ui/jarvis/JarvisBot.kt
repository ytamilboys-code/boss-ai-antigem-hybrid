package ai.antigem.ui.jarvis

import ai.antigem.R
import ai.antigem.data.jarvis.JarvisAvatar
import ai.antigem.data.jarvis.JarvisController.Phase
import ai.antigem.data.jarvis.JarvisPreferences
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp

@Composable
internal fun KettvanOrb(
    phase: Phase,
    level: Float,
    size: Dp,
    avatar: ImageBitmap?,
    decorations: DrawScope.(Offset, Float) -> Unit = { _, _ -> }
) {
    val (accent, period) = when (phase) {
        Phase.LISTENING -> Color(0xFF35C8FF) to 850
        Phase.THINKING -> Color(0xFFFFC247) to 550
        Phase.SPEAKING -> Color(0xFFFFC247) to 360
        else -> Color(0xFFB51F32) to 1800
    }
    val pulse by rememberInfiniteTransition(label = "orb glow").animateFloat(
        0.35f, 0.85f, infiniteRepeatable(tween(period), RepeatMode.Reverse), label = "pulse"
    )
    val voice by animateFloatAsState(level.coerceIn(0f, 1f), tween(90), label = "voice")
    val scale = if (avatar == null) 1f else JarvisPreferences.avatarScale.state.collectAsState().value.coerceIn(0.6f, 1f)
    Box(Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.matchParentSize()) {
            val r = this.size.minDimension / 2f
            drawCircle(
                Brush.radialGradient(0.72f to accent.copy(alpha = pulse * 0.58f), 1f to Color.Transparent, center = center, radius = r),
                radius = r
            )
            drawCircle(accent.copy(alpha = (pulse + voice * 0.35f).coerceAtMost(1f)), r * 0.86f, style = Stroke(r * 0.075f))
        }
        Image(
            painter = if (avatar == null) painterResource(R.drawable.ic_kettvan_orb) else BitmapPainter(avatar),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(size * 0.78f * scale).clip(CircleShape).background(Color(0xFF090B12))
        )
        Canvas(Modifier.matchParentSize()) { decorations(center, this.size.minDimension / 2f) }
    }
}

/** The default emblem or the user's idle picture on assistant buttons and cards. */
@Composable
fun JarvisBotIcon(size: Dp, color: Color = Cyan, modifier: Modifier = Modifier, animated: Boolean = false, visor: Color = Color(0xFF07101C)) {
    val avatar = jarvisAvatar()?.get(JarvisAvatar.Slot.IDLE)
    if (animated) {
        Box(modifier, contentAlignment = Alignment.Center) { KettvanOrb(Phase.IDLE, 0f, size, avatar) }
    } else {
        Image(
            painter = if (avatar == null) painterResource(R.drawable.ic_boss_king_emblem) else BitmapPainter(avatar),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = color.alpha,
            modifier = modifier.size(size).clip(CircleShape).background(visor)
        )
    }
}

/** The bot on a round glass badge (headers, the event card); the user's banner picture while the custom avatar is on. */
@Composable
fun JarvisBotBadge(size: Dp, color: Color = Cyan, animated: Boolean = false) {
    val avatar = jarvisAvatar()?.get(JarvisAvatar.Slot.BANNER)
    val fill = if (avatar != null) JarvisPreferences.avatarScale.state.collectAsState().value else 1f
    Box(Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(size)) {
            val c = Offset(this.size.width / 2, this.size.height / 2)
            val r = this.size.minDimension / 2
            drawCircle(Brush.radialGradient(listOf(Color(0xFF16233A), Color(0xFF0A0F1C)), c, r), radius = r, center = c)
            drawCircle(color.copy(alpha = 0.55f), radius = r * 0.94f, center = c, style = Stroke(width = r * 0.07f))
            if (avatar != null) drawAvatar(avatar, c, r * 0.88f * fill.coerceIn(0.6f, 1f))
        }
        if (avatar == null) JarvisBotIcon(size * 0.82f, color, animated = animated)
    }
}
