package com.streampie.stream_pie.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.pedro.rtplibrary.view.OpenGlView

@Composable
fun StreamScreen() {

    var isLive by remember { mutableStateOf(false) }

    var streamManager by remember { mutableStateOf<StreamManager?>(null) }
    var openGlView by remember { mutableStateOf<OpenGlView?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        // 🔥 STREAM PREVIEW (SAFE INITIALIZATION)
        StreamPreview { view ->
            openGlView = view
            streamManager = StreamManager(view)
        }

        // 🔴 LIVE / OFFLINE indicator
        Text(
            text = if (isLive) "🔴 LIVE" else "⚫ OFFLINE",
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp),
            color = Color.White
        )

        // 🎬 Go Live Button
        Button(
            onClick = {

                if (!isLive) {
                    // 🔥 START STREAM
                    streamManager?.startPreview()
                    streamManager?.startStream(
                        "rtmp://a.rtmp.youtube.com/live2/rfq2-r0xs-hv80-fy9q-1eb6"
                    )
                    isLive = true
                } else {
                    // 🛑 STOP STREAM
                    streamManager?.stopStream()
                    isLive = false
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(20.dp)
        ) {
            Text(if (isLive) "Stop" else "Go Live")
        }
    }
}