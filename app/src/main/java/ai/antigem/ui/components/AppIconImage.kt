package ai.antigem.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import ai.antigem.R

/** The BOSS AI launcher artwork for in-app icon surfaces. */
@Composable
fun AppIconImage(contentDescription: String?, modifier: Modifier = Modifier) {
    Box(modifier.clipToBounds(), contentAlignment = Alignment.Center) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_background),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize().graphicsLayer { scaleX = 1.5f; scaleY = 1.5f }
        )
        Image(
            painter = painterResource(R.drawable.ic_kettvan_orb),
            contentDescription = contentDescription,
            modifier = Modifier.matchParentSize().graphicsLayer { scaleX = 0.84f; scaleY = 0.84f }
        )
    }
}
