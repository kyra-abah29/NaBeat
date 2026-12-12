package id.nabeat.music.innertube.pages

import id.nabeat.music.innertube.models.SongItem

data class PlaylistContinuationPage(
    val songs: List<SongItem>,
    val continuation: String?,
)
