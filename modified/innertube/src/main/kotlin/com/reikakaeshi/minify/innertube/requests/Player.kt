package com.reikakaeshi.minify.innertube.requests

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import com.reikakaeshi.minify.innertube.Innertube
import com.reikakaeshi.minify.innertube.models.PlayerResponse
import com.reikakaeshi.minify.innertube.models.bodies.PlayerBody
import com.reikakaeshi.minify.innertube.utils.runCatchingNonCancellable

suspend fun Innertube.player(body: PlayerBody) = runCatchingNonCancellable {
    client.post(player) {
        setBody(body)
        mask("playabilityStatus.status,playerConfig.audioConfig,streamingData.adaptiveFormats,videoDetails.videoId")
    }.body<PlayerResponse>()
}
