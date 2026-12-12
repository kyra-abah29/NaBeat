/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package id.nabeat.music.music.lyrics

import android.content.Context
import id.nabeat.music.music.betterlyrics.BetterLyrics
import id.nabeat.music.music.constants.EnableBetterLyricsKey
import id.nabeat.music.music.utils.dataStore
import id.nabeat.music.music.utils.get

object BetterLyricsProvider : LyricsProvider {
    override val name = "BetterLyrics"

    override fun isEnabled(context: Context): Boolean = context.dataStore[EnableBetterLyricsKey] ?: true

    override suspend fun getLyrics(
        context: Context,
        id: String,
        title: String,
        artist: String,
        duration: Int,
        album: String?,
    ): Result<String> = BetterLyrics.getLyrics(title, artist, duration, album)
}
