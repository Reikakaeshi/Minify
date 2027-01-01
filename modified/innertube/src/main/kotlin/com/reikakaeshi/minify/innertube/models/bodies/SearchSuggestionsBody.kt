package com.reikakaeshi.minify.innertube.models.bodies

import com.reikakaeshi.minify.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class SearchSuggestionsBody(
    val context: Context = Context.DefaultWeb,
    val input: String
)
