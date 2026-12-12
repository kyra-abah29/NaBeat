package id.nabeat.music.innertube.pages

import id.nabeat.music.innertube.models.YTItem

data class LibraryContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
