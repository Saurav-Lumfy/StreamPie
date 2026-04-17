package com.streampie.stream_pie.ui.home

import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import com.pedro.rtplibrary.view.OpenGlView

@Composable
fun StreamPreview(onViewReady: (OpenGlView) -> Unit) {

    AndroidView(
        factory = { context ->
            val openGlView = OpenGlView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }

            // 🔥 Wait until surface is ready
            openGlView.post {
                onViewReady(openGlView)
            }

            openGlView
        }
    )
}