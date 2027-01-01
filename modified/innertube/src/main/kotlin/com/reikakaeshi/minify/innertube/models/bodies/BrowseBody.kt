package com.reikakaeshi.minify.innertube.models.bodies

import com.reikakaeshi.minify.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class BrowseBody(
    val context: Context = Context.DefaultWeb,
    val browseId: String,
    val params: String? = null
)
