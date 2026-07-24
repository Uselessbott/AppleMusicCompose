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
import androidx.compose.ui.text.font.FontWeight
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
