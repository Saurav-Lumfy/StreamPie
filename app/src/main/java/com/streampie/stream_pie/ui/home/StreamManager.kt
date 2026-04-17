package com.streampie.stream_pie.ui.home

import com.pedro.rtplibrary.rtmp.RtmpCamera2
import com.pedro.rtplibrary.view.OpenGlView
import com.pedro.rtmp.utils.ConnectCheckerRtmp

class StreamManager(openGlView: OpenGlView) {

    private val rtmpCamera = RtmpCamera2(openGlView, object : ConnectCheckerRtmp {

        override fun onConnectionStartedRtmp(rtmpUrl: String) {}

        override fun onConnectionSuccessRtmp() {}

        override fun onConnectionFailedRtmp(reason: String) {
            println("STREAM ERROR: $reason")
        }

        override fun onNewBitrateRtmp(bitrate: Long) {}

        override fun onDisconnectRtmp() {}

        override fun onAuthErrorRtmp() {}

        override fun onAuthSuccessRtmp() {}
    })

    // 🔥 START PREVIEW (CALL ONCE)
    fun startPreview() {
        rtmpCamera.startPreview()
    }

    // 🔥 START STREAM (NO preview here)
    fun startStream(streamUrl: String) {
        if (!rtmpCamera.isStreaming) {

            val prepared = rtmpCamera.prepareVideo() && rtmpCamera.prepareAudio()

            if (prepared) {
                rtmpCamera.startStream(streamUrl)
            }
        }
    }

    fun stopStream() {
        if (rtmpCamera.isStreaming) {
            rtmpCamera.stopStream()
        }
    }
}