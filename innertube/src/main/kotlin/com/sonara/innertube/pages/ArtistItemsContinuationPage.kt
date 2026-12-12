package id.nabeat.music.innertube.pages

import id.nabeat.music.innertube.models.YTItem

data class ArtistItemsContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
