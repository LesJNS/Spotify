package com.example.spotify.data

data class Track(
    val id: Int,
    val title: String,
    val artist: String,
    val duration: String,
    val coverUrl: String
)


data class Playlist(
    val id: String,
    val title: String,
    val editor: String,
    val info: String,
    val followers: String,
    val tracks: List<Track>,
    val coverUrl: String
)

val demoPlaylist = Playlist(
    id = "top_hits",
    title = "Today's Top Hits",
    editor = "Spotify",
    info = "2h 30m",
    followers = "35,212,210 saves",
    coverUrl = "https://static.wikia.nocookie.net/taylorswift/images/7/77/Fearless_%28Taylor%27s_version%29_-_Portada.jpg/revision/latest?cb=20210211141117&path-prefix=es",
    tracks = listOf(
        Track(1, "Busy Woman", "Sabrina Carpenter", "2:43", "https://i.scdn.co/image/ab67616d00001e02de84adf0e48248ea2d769c3e"),
        Track(2, "Die With A Smile", "Lady Gaga, Bruno Mars", "3:32", "https://www.lahiguera.net/musicalia/artistas/lady_gaga/disco/14017/tema/31095/lady_gaga_die_with_a_smile-portada.jpg"),
        Track(3, "Messy", "Lola Young", "2:58", "https://i.scdn.co/image/ab67616d00001e02a0cb974834e04f46b63b99a8"),
        Track(4, "Hazme Olvidarla", "Willie Gonzales", "5:37", "https://i.scdn.co/image/ab67616d0000b273bde5a7675c3050204cd55f27") ,
        Track(5, "Labios Rotos - En Vivo Desde Mexico /2010", "Zoé", "4:03", "https://i.scdn.co/image/ab67616d0000b2739abba2e4a7600af6c16988a9")

))

