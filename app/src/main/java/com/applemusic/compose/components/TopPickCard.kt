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
import androidx.compose.ui.text.font.FontWeight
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
