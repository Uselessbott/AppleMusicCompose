package com.applemusic.compose.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.applemusic.compose.Routes
import com.applemusic.compose.data.MusicData
import com.applemusic.compose.ui.components.ArtistCircleCard
import com.applemusic.compose.ui.components.BlurredAppBar
import com.applemusic.compose.ui.components.SectionHeader
import com.applemusic.compose.ui.components.SongCard
import com.applemusic.compose.ui.components.TopPickCard
import com.applemusic.compose.ui.theme.ScaffoldBackground
import kotlin.random.Random

@Composable
fun HomeScreen(navController: NavController) {
    // Flutter: Random().nextInt(constants.song.length) — reproduced exactly
    // remember prevents reshuffling on recomposition
    val discoverSongs = remember {
        List(10) { MusicData.songs[Random.nextInt(MusicData.songs.size)] }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScaffoldBackground)
            .verticalScroll(rememberScrollState()),
    ) {
        BlurredAppBar(title = "Home")
        Spacer(Modifier.height(15.dp))

        SectionHeader(title = "Top Picks For You")
        Box(modifier = Modifier.fillMaxWidth().height(450.dp)) {
            Row(modifier = Modifier.fillMaxSize().horizontalScroll(rememberScrollState()).padding(10.dp)) {
                MusicData.topPicks.forEachIndexed { index, topPick ->
                    TopPickCard(
                        topMsg = topPick.topMsg, imageUrl = topPick.image,
                        title = topPick.title, artist = topPick.artist,
                        onClick = { navController.navigate("${Routes.ARTIST}?index=${index + 1}") },
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        SectionHeader(title = "Now in Spatial Audio", showChevron = true,
            onClick = { navController.navigate(Routes.MUSIC_LIST) })
        Spacer(Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth().height(250.dp).background(Color(0xFF1C1C1C))) {
            Row(modifier = Modifier.fillMaxSize().horizontalScroll(rememberScrollState()).padding(10.dp)) {
                MusicData.songs.take(7).forEachIndexed { index, song ->
                    SongCard(
                        imageUrl = song.image, title = song.title, artist = song.artist,
                        cornerRadius = 12.dp,
                        onClick = { navController.navigate("${Routes.PLAYER}?index=$index") },
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        SectionHeader(title = "Discover More of Apple Music")
        Box(modifier = Modifier.fillMaxWidth().height(250.dp)) {
            Row(modifier = Modifier.fillMaxSize().horizontalScroll(rememberScrollState()).padding(10.dp)) {
                discoverSongs.forEach { song ->
                    SongCard(
                        imageUrl = song.image, title = song.title, artist = song.artist,
                        cornerRadius = 10.dp, topTextPadding = 2.5.dp, onClick = {},
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        SectionHeader(title = "Favourite Artists", showChevron = true,
            onClick = { navController.navigate(Routes.ARTIST_LIST) })
        Box(modifier = Modifier.fillMaxWidth().height(250.dp)) {
            Row(modifier = Modifier.fillMaxSize().horizontalScroll(rememberScrollState())) {
                MusicData.artists.forEachIndexed { outerIndex, artistList ->
                    val firstArtist = artistList.firstOrNull() ?: return@forEachIndexed
                    ArtistCircleCard(
                        artistName = firstArtist.artist, imageUrl = firstArtist.artistImg,
                        onClick = { navController.navigate("${Routes.ARTIST}?index=$outerIndex") },
                    )
                }
            }
        }

        Spacer(Modifier.height(80.dp))
    }
}
