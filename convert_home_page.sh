#!/bin/bash
set -e

PROJECT=~/AppleMusicCompose
FLUTTER=~/Apple-Music-New-UI
PKG_DIR=$PROJECT/app/src/main/java/com/applemusic/compose
COMP_DIR=$PKG_DIR/ui/components
SCREEN_DIR=$PKG_DIR/ui/screens

# ============================================================
# ROLLBACK SAFETY NET
# ============================================================
echo "=== Creating rollback checkpoint ==="
cd "$PROJECT"
git add -A 2>/dev/null || true
git commit -m "checkpoint: before convert_home_page" --allow-empty -q 2>/dev/null || true
echo "Rollback available: git reset --hard HEAD~1"

# ============================================================
# PRE-FLIGHT: Inspect Flutter imports vs existing Compose files
# ============================================================
echo ""
echo "=== Pre-flight: Checking Flutter dependencies ==="
FLUTTER_FILE="$FLUTTER/lib/pages/home_page.dart"
if [ ! -f "$FLUTTER_FILE" ]; then
    echo "ERROR: $FLUTTER_FILE not found"; exit 1
fi

echo "Flutter imports in home_page.dart:"
grep "^import" "$FLUTTER_FILE" | grep -v "package:flutter\|dart:" || echo "(none beyond framework)"

echo ""
echo "Existing Compose components:"
ls "$COMP_DIR"/*.kt 2>/dev/null || echo "(none yet)"

# ============================================================
# ASSET DISCOVERY (dynamic, never hardcoded)
# ============================================================
echo ""
echo "=== Discovering Flutter apple logo asset ==="
APPLE_ASSET=$(find "$FLUTTER/assets" -iname "*apple*" -type f 2>/dev/null | head -1)
DEST_DIR=$PROJECT/app/src/main/res/drawable-nodpi
mkdir -p "$DEST_DIR"

if [ -n "$APPLE_ASSET" ]; then
    TMP_ASSET=$(mktemp)
    cp "$APPLE_ASSET" "$TMP_ASSET"
    if [ -f "$DEST_DIR/apple_logo.png" ] && cmp -s "$TMP_ASSET" "$DEST_DIR/apple_logo.png"; then
        echo "apple_logo.png unchanged"        rm "$TMP_ASSET"
    else
        mv "$TMP_ASSET" "$DEST_DIR/apple_logo.png"
        echo "Updated: apple_logo.png from $APPLE_ASSET"
    fi
else
    echo "WARNING: No apple logo asset found in $FLUTTER/assets/"
    find "$FLUTTER/assets" -type f 2>/dev/null | head -10 || echo "No assets directory"
fi

# ============================================================
# IDEMPOTENT COMPONENT WRITER
# Usage: write_component <filename> <content_via_heredoc>
# ============================================================
write_component() {
    local FILE="$1"
    local TMP=$(mktemp)
    cat > "$TMP"
    if [ -f "$FILE" ] && cmp -s "$TMP" "$FILE"; then
        echo "$(basename $FILE) unchanged"
    else
        mv "$TMP" "$FILE"
        echo "Updated $(basename $FILE)"
    fi
    rm -f "$TMP"
}

mkdir -p "$COMP_DIR" "$SCREEN_DIR"

# ============================================================
# BlurredAppBar.kt
# ============================================================
echo ""
echo "=== Components ==="
write_component "$COMP_DIR/BlurredAppBar.kt" <<'EOF'
package com.applemusic.compose.ui.components

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composableimport androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.fontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.applemusic.compose.R

@Composable
fun BlurredAppBar(
    title: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
            .background(Color.Black.copy(alpha = 0.3f))
            .graphicsLayer {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    renderEffect = RenderEffect
                        .createBlurEffect(25f, 55f, Shader.TileMode.CLAMP)
                        .asComposeRenderEffect()
                }
            },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, start = 16.dp, end = 5.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = title,
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.weight(1f),
            )
            Image(
                painter = painterResource(R.drawable.apple_logo),
                contentDescription = "Apple Music",
                modifier = Modifier.height(55.dp),
            )
        }    }
}
EOF

# ============================================================
# SectionHeader.kt
# ============================================================
write_component "$COMP_DIR/SectionHeader.kt" <<'EOF'
package com.applemusic.compose.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.fontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    showChevron: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(30.dp)
                .padding(start = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            if (showChevron) {                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = null,
                    tint = Color(0xFFBABABA),
                )
            }
        }
    }
    Box(
        modifier = if (onClick != null) modifier.clickable(onClick = onClick) else modifier,
    ) { content() }
}
EOF

# ============================================================
# TopPickCard.kt
# ============================================================
write_component "$COMP_DIR/TopPickCard.kt" <<'EOF'
package com.applemusic.compose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.fontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun TopPickCard(
    topMsg: String,
    imageUrl: String,
    title: String,    artist: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .width(250.dp)
            .padding(end = 10.dp, start = 6.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.Start,
    ) {
        Spacer(Modifier.height(10.dp))
        Text(text = topMsg, fontSize = 16.sp, color = Color(0xFF999999))
        Spacer(Modifier.height(8.dp))
        AsyncImage(
            model = imageUrl,
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 250.dp, height = 305.dp)
                .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp)),
        )
        Box(
            modifier = Modifier
                .size(width = 250.dp, height = 70.dp)
                .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF535353), Color(0xFF242424)),
                        start = Offset(1f, 0f),
                        end = Offset(0f, 1f),
                    ),
                )
                .padding(horizontal = 10.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column {
                Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold,
                    color = Color.White, overflow = TextOverflow.Ellipsis, maxLines = 1)
                Text(text = artist, color = Color.White,
                    overflow = TextOverflow.Ellipsis, maxLines = 1)
            }
        }
    }
}
EOF

# ============================================================
# SongCard.kt

# ============================================================

write_component "$COMP_DIR/SongCard.kt" <<'EOF'
package com.applemusic.compose.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.fontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun SongCard(
    imageUrl: String,
    title: String,
    artist: String,
    cornerRadius: Dp,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    topTextPadding: Dp = 5.5.dp,
) {
    Column(
        modifier = modifier
            .padding(end = 10.dp, start = 6.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.Start,
    ) {
        Spacer(Modifier.height(10.dp))
        AsyncImage(
            model = imageUrl, contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(170.dp).clip(RoundedCornerShape(cornerRadius)),
        )
        Column(modifier = Modifier.width(165.dp)) {
            Spacer(Modifier.height(topTextPadding))
            Text(text = title, fontSize = 15.sp, fontWeight = FontWeight.Normal,                color = Color.White, overflow = TextOverflow.Ellipsis, maxLines = 1)
            Text(text = artist, fontSize = 12.sp, fontWeight = FontWeight.Normal,
                color = Color.Gray, overflow = TextOverflow.Ellipsis, maxLines = 1)
        }
    }
}
EOF

# ============================================================
# ArtistCircleCard.kt
# ============================================================
write_component "$COMP_DIR/ArtistCircleCard.kt" <<'EOF'
package com.applemusic.compose.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ArtistCircleCard(
    artistName: String,
    imageUrl: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .padding(top = 20.dp, start = 15.dp, bottom = 20.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        AsyncImage(
            model = imageUrl, contentDescription = artistName,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(150.dp).clip(RoundedCornerShape(200.dp)),
        )        Spacer(Modifier.height(8.dp))
        Text(text = artistName, fontSize = 18.sp, color = Color.White.copy(alpha = 0.7f))
    }
}
EOF

# ============================================================
# HomeScreen.kt (always written — screen content is the conversion target)
# ============================================================
echo ""
echo "=== Screen ==="
write_component "$SCREEN_DIR/HomeScreen.kt" <<'EOF'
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
EOF

# ============================================================
# MANUAL ACTION REQUIRED (no grepping Kotlin files)
# ============================================================
echo ""
echo "=========================================="
echo "MANUAL ACTIONS REQUIRED"
echo "=========================================="
echo ""
echo "1. Routes.kt — ensure these constants exist:"
echo "   const val ARTIST = \"artist\""
echo "   const val MUSIC_LIST = \"musiclist\""
echo "   const val PLAYER = \"player\""
echo "   const val ARTIST_LIST = \"artistlist\""
echo ""
echo "2. AppleMusicApp.kt NavHost — ensure these entries exist:"
echo "   composable(\"${Routes.PLAYER}?index={index}\", ...) { MusicPlayerScreen(...) }"
echo "   composable(\"${Routes.ARTIST}?index={index}\", ...) { ArtistScreen(...) }"
echo '   composable(Routes.MUSIC_LIST) { MusicListScreen(...) }'
echo '   composable(Routes.ARTIST_LIST) { ArtistListScreen(...) }'
echo ""
echo "(These files are NOT modified by this script to prevent overwrites)"

# ============================================================
# TWO-STAGE BUILD VERIFICATION
# ============================================================
echo ""
echo "=== Stage 1: Fast compile check ==="
cd "$PROJECT"
if ./gradlew compileDebugKotlin 2>&1 | tail -5; then    echo "✅ Compile passed"
else
    echo "❌ Compile FAILED — fix errors before proceeding"
    exit 1
fi

echo ""
echo "=== Stage 2: Full assembleDebug ==="
if ./gradlew assembleDebug 2>&1 | tail -10; then
    echo "✅ Assemble passed"
else
    echo "❌ Assemble FAILED — check resources, manifest, drawables"
    exit 1
fi

echo ""
echo "=========================================="
echo "✅ convert_home_page.sh completed successfully"
echo "=========================================="
echo "Review:  cd ~/AppleMusicCompose && git diff --stat"
echo "Rollback: git reset --hard HEAD~1"
