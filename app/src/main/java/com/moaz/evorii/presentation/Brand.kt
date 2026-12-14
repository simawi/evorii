package com.moaz.evorii.presentation

import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext

/**
 * Official EVORII brand images, exactly as sent by Moaz on 2026-12-14:
 * the full logo, the symbol cropped from it, and the EVORII wordmark.
 * They are stored as base64 text assets because the GitHub connector
 * pushes UTF-8 files only, not binary images. Do not redraw them.
 */
@Composable
fun BrandImage(asset: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val bitmap = remember(asset) {
        runCatching {
            val encoded = context.assets.open(asset).bufferedReader().readText()
                .filterNot { it.isWhitespace() }
            val bytes = Base64.decode(encoded, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        }.getOrNull()
    }
    if (bitmap != null) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = "EVORII",
            modifier = modifier,
            contentScale = ContentScale.Fit
        )
    } else {
        Text("EVORII", modifier = modifier)
    }
}
