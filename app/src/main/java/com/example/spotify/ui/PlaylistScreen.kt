package com.example.spotify.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.spotify.data.Playlist
import com.example.spotify.data.Track

@Composable
fun PlaylistScreen(playlist: Playlist) {
    Scaffold(
        containerColor = Color(0xFF121212),
        bottomBar = {
            Column {
                MiniPlayer(
                    title = "Eres Tú",
                    artist = "Carla Morrison",
                    coverUrl = "https://feeling.com.mx/i/s/230/carla-morrison-dejenme-llorar.jpg"
                )
                BottomNavBar()
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF121212))
                .padding(padding)
        ) {
            item { PlaylistHeader(playlist) }
            item { ActionRow() }
            items(playlist.tracks) { track ->
                TrackRow(track)
            }
        }
    }
}

@Composable
fun PlaylistHeader(playlist: Playlist) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
    ) {
        // Imagen de portada
        AsyncImage(
            model = playlist.coverUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Degradado
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color(0xFF121212)),
                    startY = 300f
                )
            )
        )

        // Contenido
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            // 👉 Título principal
            Text(
                playlist.title,
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(Modifier.height(8.dp))

            // 👉 Logo + texto Spotify
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = "https://e7.pngegg.com/pngimages/18/942/png-clipart-spotify-computer-icons-music-transparency-logo-spotify-logo-grass.png",
                    contentDescription = "Spotify",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "Spotify",
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                )
            }

            Spacer(Modifier.height(8.dp))

            // 👉 Seguidores + duración
            Text(
                "${playlist.followers} saves • ${playlist.info}",
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
        }

        // 👉 Solo el botón Play verde en la esquina inferior derecha
        IconButton(
            onClick = { },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(56.dp)
                .clip(CircleShape)
                .background(Color(0xFF1DB954))
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Play",
                tint = Color.Black,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun ActionRow() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            IconButton(onClick = { }) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = "Like", tint = Color.White)
            }
            IconButton(onClick = { }) {
                Icon(Icons.Default.ArrowDownward, contentDescription = "Download", tint = Color.White)
            }
            IconButton(onClick = { }) {
                Icon(Icons.Default.MoreVert, contentDescription = "More", tint = Color.White)
            }
        }

        // 👉 Aquí sí va Shuffle (solamente en ActionRow)
        FilledTonalButton(
            onClick = { },
            colors = ButtonDefaults.filledTonalButtonColors(containerColor = Color.DarkGray)
        ) {
            Icon(Icons.Default.Shuffle, contentDescription = "Shuffle", tint = Color.White)
            Spacer(Modifier.width(6.dp))
            Text("Shuffle", color = Color.White)
        }
    }
}

@Composable
fun TrackRow(track: Track) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = track.coverUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(6.dp))
        )

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(track.title, color = Color.White, fontWeight = FontWeight.SemiBold)
            Text(track.artist, color = Color.Gray)
        }

        Text(track.duration, color = Color.LightGray)

        IconButton(onClick = { }) {
            Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = Color.White)
        }
    }
}

@Composable
fun MiniPlayer(
    title: String,
    artist: String,
    coverUrl: String,
    progress: Float = 0.3f
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF3A1A6F)) // morado oscuro
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = coverUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(45.dp)
                    .clip(RoundedCornerShape(4.dp))
            )

            Spacer(Modifier.width(8.dp))

            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text(artist, color = Color.LightGray, maxLines = 1)
            }

            IconButton(onClick = { }) {
                Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White)
            }
        }

        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp),
            color = Color.White,
            trackColor = Color(0xFF5A2D91)
        )
    }
}

@Composable
fun BottomNavBar() {
    NavigationBar(containerColor = Color(0xFF121212)) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
            label = { Text("Search") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.LibraryBooks, contentDescription = "Library") },
            label = { Text("Library") }
        )
    }
}
