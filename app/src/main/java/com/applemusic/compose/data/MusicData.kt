package com.applemusic.compose.data

data class TopPick(
    val topMsg: String,
    val image: String,
    val title: String,
    val artist: String,
    val song: String,
)

data class Song(
    val id: String,
    val title: String,
    val album: String,
    val artist: String,
    val genre: String,
    val source: String,
    val image: String,
    val trackNumber: Int,
    val totalTrackCount: Int,
    val duration: Int,
    val site: String,
)

data class ArtistSong(
    val artist: String,
    val artistImg: String,
    val image: String,    val song: String,
    val album: String,
)

data class BrowseCategory(
    val image: String,
    val title: String,
)

object MusicData {

    val topPicks: List<TopPick> = listOf(
        TopPick("Pop Hits", "https://t2.genius.com/unsafe/897x0/https%3A%2F%2Fimages.genius.com%2F5c2187170c83651bacd3424b69089407.1000x1000x1.jpg", "Havana", "Camila Cabello", "Havana"),
        TopPick("Dance Floor Anthems", "https://apeconcerts.com/wp-content/uploads/2022/02/20210812_The_Chainsmokers_Comp_Duo_BW.jpg", "Collage", "The Chainsmokers", "Closer"),
        TopPick("Hot Tracks", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "Expectations", "Bebe Rexha", "Meant to Be"),
        TopPick("Top Hits", "https://i.pinimg.com/564x/ca/53/33/ca53335450cf94b1183159859582e49e.jpg", "Scorpion", "Drake", "God's Plan"),
        TopPick("Pop Sensation", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "Justice", "Justin Bieber", "Peaches"),
        TopPick("Chart Toppers", "https://i.pinimg.com/564x/4f/86/c3/4f86c3073efb1e6aeda192d70d40b7d2.jpg", "After Hours", "The Weeknd", "Blinding Lights"),
        TopPick("Summer Vibes", "https://pyxis.nymag.com/v1/imgs/bbd/548/389fe4f4ad9bfe3433aa226af52cacec00-02-dj-khaled-weight-watchers.rhorizontal.w700.jpg", "Grateful", "DJ Khaled", "Wild Thoughts"),
        TopPick("Feel Good Hits", "https://upload.wikimedia.org/wikipedia/en/7/73/Selena_Gomez_and_Marshmello_Wolves.jpg?20171024151659", "Wolves", "Selena Gomez", "Wolves"),
        TopPick("Made for you", "https://upload.wikimedia.org/wikipedia/en/1/1b/Joji_-_Nectar.png", "Nectar", "Joji", "Glimpse of Us"),
        TopPick("New Release", "https://static.stereogum.com/uploads/2023/03/LDR-Tunnel-1679672318-1000x1000.jpg", "Ocean Blvd", "Lana Del Rey", "A&W"),
        TopPick("Featuring Tame Impala", "https://qodeinteractive.com/magazine/wp-content/uploads/2020/06/16-Tame-Impala.jpg", "Currents", "Tame Impala", "The Less I Know The Better"),
        TopPick("Made for you", "https://t2.gstatic.com/licensed-image?q=tbn:ANd9GcT9kry1myZTi2dMJ7OtgJjmdT__lImpI-pJ9mdq42Cz8HhIet_ro_Obp6q4xbksBbpT", "The Dark Side of the Moon", "Pink Floyd", "Time"),
        TopPick("Featuring Nico", "https://upload.wikimedia.org/wikipedia/en/0/0c/Velvet_Underground_and_Nico.jpg", "The Velvet Underground & Nico", "The Velvet Underground", "Heroin"),
    )

    val songs: List<Song> = listOf(
        Song("wake_up_01", "Intro - The Way Of Waking Up (feat. Alan Watts)", "Wake Up", "The Kyoto Connection", "Electronic", "https://drive.google.com/file/d/1-yIoM87DhW0ZPKwnvzxLI-8nFO1kGW2A/view", "https://d1csarkz8obe9u.cloudfront.net/posterpreviews/love-song-mixtape-album-cover-template-design-250a66b33422287542e2690b437f881b_screen.jpg?ts=1635176340", 1, 13, 90, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_02", "Geisha", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/02_-_Geisha.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 2, 13, 267, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_03", "Voyage I - Waterfall", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/03_-_Voyage_I_-_Waterfall.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 3, 13, 264, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_04", "The Music In You", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/04_-_The_Music_In_You.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 4, 13, 223, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_05", "The Calm Before The Storm", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/05_-_The_Calm_Before_The_Storm.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 5, 13, 229, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_06", "No Pain, No Gain", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/06_-_No_Pain_No_Gain.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 6, 13, 304, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_07", "Voyage II - Satori", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/07_-_Voyage_II_-_Satori.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 7, 13, 256, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_08", "Reveal the Magic", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/08_-_Reveal_the_Magic.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 8, 13, 293, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_09", "Hachiko (The Faithtful Dog)", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/09_-_Hachiko_The_Faithtful_Dog.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 9, 13, 185, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_10", "Wake Up", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/10_-_Wake_Up.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 10, 13, 251, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_11", "Voyage III - The Space Between Us", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/11_-_Voyage_III_-_The_Space_Between_Us.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 11, 13, 290, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_12", "Ume No Kaori (feat. Sunawai)", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/12_-_Ume_No_Kaori_feat_Sunawai.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 12, 13, 334, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("wake_up_13", "Outro - Totally Here and Now (feat. Alan Watts)", "Wake Up", "The Kyoto Connection", "Electronic", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/13_-_Outro_-_Totally_Here_and_Now_feat_Alan_Watts.mp3", "https://storage.googleapis.com/uamp/The_Kyoto_Connection_-_Wake_Up/art.jpg", 13, 13, 242, "http://freemusicarchive.org/music/The_Kyoto_Connection/Wake_Up_1957/"),
        Song("jazz_in_paris", "Jazz in Paris", "Jazz & Blues", "Media Right Productions", "Jazz & Blues", "https://storage.googleapis.com/automotive-media/Jazz_In_Paris.mp3", "https://storage.googleapis.com/automotive-media/album_art.jpg", 1, 6, 103, "https://www.youtube.com/audiolibrary/music"),
        Song("the_messenger", "The Messenger", "Jazz & Blues", "Silent Partner", "Jazz & Blues", "https://storage.googleapis.com/automotive-media/The_Messenger.mp3", "https://storage.googleapis.com/automotive-media/album_art.jpg", 2, 6, 132, "https://www.youtube.com/audiolibrary/music"),
        Song("talkies", "Talkies", "Jazz & Blues", "Huma-Huma", "Jazz & Blues", "https://storage.googleapis.com/automotive-media/Talkies.mp3", "https://storage.googleapis.com/automotive-media/album_art.jpg", 3, 6, 162, "https://www.youtube.com/audiolibrary/music"),
        Song("on_the_bach", "On the Bach", "Cinematic", "Jingle Punks", "Cinematic", "https://storage.googleapis.com/automotive-media/On_the_Bach.mp3", "https://storage.googleapis.com/automotive-media/album_art.jpg", 4, 6, 66, "https://www.youtube.com/audiolibrary/music"),
        Song("the_story_unfolds", "The Story Unfolds", "Cinematic", "Jingle Punks", "Cinematic", "https://storage.googleapis.com/automotive-media/The_Story_Unfolds.mp3", "https://storage.googleapis.com/automotive-media/album_art.jpg", 5, 6, 91, "https://www.youtube.com/audiolibrary/music"),
        Song("drop_and_roll", "Drop and Roll", "Youtube Audio Library Rock", "Silent Partner", "Rock", "https://storage.googleapis.com/automotive-media/Drop_and_Roll.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 1, 7, 121, "https://www.youtube.com/audiolibrary/music"),
        Song("motocross", "Motocross", "Youtube Audio Library Rock", "Topher Mohr and Alex Elena", "Rock", "https://storage.googleapis.com/automotive-media/Motocross.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 2, 7, 182, "https://www.youtube.com/audiolibrary/music"),
        Song("wish_youd_come_true", "Wish You'd Come True", "Youtube Audio Library Rock", "The 126ers", "Rock", "https://storage.googleapis.com/automotive-media/Wish_You_d_Come_True.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 3, 7, 169, "https://www.youtube.com/audiolibrary/music"),
        Song("awakening", "Awakening", "Youtube Audio Library Rock", "Silent Partner", "Rock", "https://storage.googleapis.com/automotive-media/Awakening.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 4, 7, 220, "https://www.youtube.com/audiolibrary/music"),        Song("home", "Home", "Youtube Audio Library Rock", "Letter Box", "Rock", "https://storage.googleapis.com/automotive-media/Home.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 5, 7, 213, "https://www.youtube.com/audiolibrary/music"),
        Song("tell_the_angels", "Tell The Angels", "Youtube Audio Library Rock", "Letter Box", "Rock", "https://storage.googleapis.com/automotive-media/Tell_The_Angels.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 6, 7, 208, "https://www.youtube.com/audiolibrary/music"),
        Song("hey_sailor", "Hey Sailor", "Youtube Audio Library Rock", "Letter Box", "Rock", "https://storage.googleapis.com/automotive-media/Hey_Sailor.mp3", "https://storage.googleapis.com/automotive-media/album_art_2.jpg", 7, 7, 193, "https://www.youtube.com/audiolibrary/music"),
        Song("keys_to_the_kingdom", "Keys To The Kingdom", "Youtube Audio Library Rock 2", "The 126ers", "Rock", "https://storage.googleapis.com/automotive-media/Keys_To_The_Kingdom.mp3", "https://storage.googleapis.com/automotive-media/album_art_3.jpg", 1, 2, 221, "https://www.youtube.com/audiolibrary/music"),
        Song("the_coldest_shoulder", "The Coldest Shoulder", "Youtube Audio Library Rock 2", "The 126ers", "Rock", "https://storage.googleapis.com/automotive-media/The_Coldest_Shoulder.mp3", "https://storage.googleapis.com/automotive-media/album_art_3.jpg", 2, 2, 160, "https://www.youtube.com/audiolibrary/music"),
        Song("spatial_01", "Pre-game marching band", "Spatial Audio", "Watson Wu", "People", "https://storage.googleapis.com/uamp/Spatial Audio/Marching band.wav", "https://storage.googleapis.com/uamp/Spatial Audio/Marching band.jpg", 1, 6, 56, "https://library.soundfield.com/track/163"),
        Song("spatial_03", "Rural market busker", "Spatial Audio", "Stephan Schutze", "Ambience", "https://storage.googleapis.com/uamp/Spatial Audio/Rural market.wav", "https://storage.googleapis.com/uamp/Spatial Audio/Rural market.jpg", 3, 6, 299, "https://library.soundfield.com/track/55"),
        Song("spatial_04", "Steamtrain interior", "Spatial Audio", "Stephan Schutze", "Ambience", "https://storage.googleapis.com/uamp/Spatial Audio/Steamtrain.wav", "https://storage.googleapis.com/uamp/Spatial Audio/Steamtrain.jpg", 4, 6, 296, "https://library.soundfield.com/track/65"),
        Song("spatial_05", "Rural road car pass", "Spatial Audio", "Stephan Schutze", "Ambience", "https://storage.googleapis.com/uamp/Spatial Audio/Car pass.wav", "https://i.pinimg.com/474x/63/d8/c2/63d8c24d77ea080d1a8dcb1cca2a683e.jpg", 5, 6, 302, "https://library.soundfield.com/track/57"),
        Song("spatial_06", "10 feet from shore", "Spatial Audio", "Watson Wu", "Ambience", "https://storage.googleapis.com/uamp/Spatial Audio/Shore.wav", "https://i.pinimg.com/474x/aa/ec/28/aaec2887892340a23889a4e98d44afcb.jpg", 6, 6, 180, "https://library.soundfield.com/track/114"),
    )

    val artists: List<List<ArtistSong>> = listOf(
        listOf(
            ArtistSong("Joji", "https://www.billboard.com/wp-content/uploads/2020/03/joji-2020-cr-Damien-Maloney-billboard-1548-1585678185.jpg?w=942&h=623&crop=1", "https://i.scdn.co/image/ab67616d0000b27308596cc28b9f5b00bfe08ae7", "Glimpse of Us", "Nectar"),
            ArtistSong("Joji", "https://www.billboard.com/wp-content/uploads/2020/03/joji-2020-cr-Damien-Maloney-billboard-1548-1585678185.jpg?w=942&h=623&crop=1", "https://i.scdn.co/image/ab67616d0000b27360ba1d6104d0475c7555a6b2", "Slow Dancing in the Dark", "BALLADS 1"),
            ArtistSong("Joji", "https://www.billboard.com/wp-content/uploads/2020/03/joji-2020-cr-Damien-Maloney-billboard-1548-1585678185.jpg?w=942&h=623&crop=1", "https://i.scdn.co/image/ab67616d0000b2734896429a87abfacd5d90587b", "Run", "BALLADS 1"),
            ArtistSong("Joji", "https://www.billboard.com/wp-content/uploads/2020/03/joji-2020-cr-Damien-Maloney-billboard-1548-1585678185.jpg?w=942&h=623&crop=1", "https://i.scdn.co/image/ab67616d0000b27323c552a7a4fdafac02e08c34", "Sanctuary", "NECTAR"),
        ),
        listOf(
            ArtistSong("The Weeknd", "https://wallpapers.com/images/high/the-weeknd-headshot-quwd94h55usagnpg.webp", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSIEfJRAzB6RbaFVaxC00CPXbdN_ewCBLMzt_9whZ9iFwu8OpBKbKunI4sN_2JbGA20ix4", "Blinding Lights", "After Hours"),
            ArtistSong("The Weeknd", "https://wallpapers.com/images/high/the-weeknd-headshot-quwd94h55usagnpg.webp", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSIEfJRAzB6RbaFVaxC00CPXbdN_ewCBLMzt_9whZ9iFwu8OpBKbKunI4sN_2JbGA20ix4", "Save Your Tears", "After Hours"),
            ArtistSong("The Weeknd", "https://wallpapers.com/images/high/the-weeknd-headshot-quwd94h55usagnpg.webp", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSIEfJRAzB6RbaFVaxC00CPXbdN_ewCBLMzt_9whZ9iFwu8OpBKbKunI4sN_2JbGA20ix4", "Heartless", "After Hours"),
            ArtistSong("The Weeknd", "https://wallpapers.com/images/high/the-weeknd-headshot-quwd94h55usagnpg.webp", "https://i.pinimg.com/564x/4f/86/c3/4f86c3073efb1e6aeda192d70d40b7d2.jpg", "In Your Eyes", "After Hours"),
        ),
        listOf(
            ArtistSong("DJ Khaled", "https://pyxis.nymag.com/v1/imgs/bbd/548/389fe4f4ad9bfe3433aa226af52cacec00-02-dj-khaled-weight-watchers.rhorizontal.w700.jpg", "https://cdns-images.dzcdn.net/images/cover/7889d07266f873721f613b847323c326/1900x1900-000000-80-0-0.jpg", "Wild Thoughts", "Grateful"),
            ArtistSong("DJ Khaled", "https://pyxis.nymag.com/v1/imgs/bbd/548/389fe4f4ad9bfe3433aa226af52cacec00-02-dj-khaled-weight-watchers.rhorizontal.w700.jpg", "https://cdns-images.dzcdn.net/images/cover/7889d07266f873721f613b847323c326/1900x1900-000000-80-0-0.jpg", "I'm the One", "Grateful"),
            ArtistSong("DJ Khaled", "https://pyxis.nymag.com/v1/imgs/bbd/548/389fe4f4ad9bfe3433aa226af52cacec00-02-dj-khaled-weight-watchers.rhorizontal.w700.jpg", "https://cdns-images.dzcdn.net/images/cover/7889d07266f873721f613b847323c326/1900x1900-000000-80-0-0.jpg", "No Brainer", "Grateful"),
            ArtistSong("DJ Khaled", "https://pyxis.nymag.com/v1/imgs/bbd/548/389fe4f4ad9bfe3433aa226af52cacec00-02-dj-khaled-weight-watchers.rhorizontal.w700.jpg", "https://i.discogs.com/bZ4OODJSVkHmfUSNknFhGKjsv6jZqmBErDe_sAvXv8o/rs:fit/g:sm/q:90/h:527/w:600/czM6Ly9kaXNjb2dz/LWRhdGFiYXNlLWlt/YWdlcy9SLTE2MDY5/MDQyLTE2MDI4NzU4/NDItMjEyMi5wbmc.jpeg", "I Got the Keys", "Major Key"),
        ),
        listOf(
            ArtistSong("Bebe Rexha", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQb08sNRpn_aOEduUwxjXm12Lclvq0Ji5zFoA&s", "Meant to Be", "Expectations"),
            ArtistSong("Bebe Rexha", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQb08sNRpn_aOEduUwxjXm12Lclvq0Ji5zFoA&s", "I'm a Mess", "Expectations"),
            ArtistSong("Bebe Rexha", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "https://upload.wikimedia.org/wikipedia/en/thumb/6/66/In_the_Name_of_Love_Cover_Art_by_Bebe_Rexha_and_Martin_Garrix.jpeg/220px-In_the_Name_of_Love_Cover_Art_by_Bebe_Rexha_and_Martin_Garrix.jpeg", "In the Name of Love", "All Your Fault"),
            ArtistSong("Bebe Rexha", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "https://c4.wallpaperflare.com/wallpaper/951/930/504/bebe-rexha-singer-music-girls-wallpaper-preview.jpg", "You Can't Stop the Girl", "The Way I Are"),
        ),
        listOf(
            ArtistSong("Justin Bieber", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "Sorry", "Purpose"),
            ArtistSong("Justin Bieber", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "Love Yourself", "Purpose"),
            ArtistSong("Justin Bieber", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "What Do You Mean?", "Purpose"),
            ArtistSong("Justin Bieber", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "https://www.adweek.com/wp-content/uploads/files/blogs/ck-bieber-hed-2014.jpg.webp", "Baby", "My World 2.0"),
        ),
        listOf(
            ArtistSong("Selena Gomez", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "Lose You to Love Me", "Rare"),
            ArtistSong("Selena Gomez", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "Bad Liar", "Revival"),
            ArtistSong("Selena Gomez", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "Come & Get It", "Stars Dance"),
            ArtistSong("Selena Gomez", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "https://people.com/thmb/dPhS8emQDGvZ-lH3FA9X5_wQws4=/750x0/filters:no_upscale():max_bytes(150000):strip_icc():focal(939x509:941x511):format(webp)/selena-gomez-0075160a584641d5861377de16b7c391.jpg", "Hands to Myself", "Revival"),
        ),
        listOf(            ArtistSong("Lana Del Rey", "https://media.themusic.com.au/images/standard/Artists/L/lana-del-rey/lana-del-rey-did-you-know.990x660.jpg", "https://i.scdn.co/image/ab67616d0000b273cb76604d9c5963544cf5be64", "Born to Die", "Born to Die"),
            ArtistSong("Lana Del Rey", "https://media.themusic.com.au/images/standard/Artists/L/lana-del-rey/lana-del-rey-did-you-know.990x660.jpg", "https://i.scdn.co/image/ab67616d00001e02aa27708d07f49c82ff0d0dae", "Video Games", "Born to Die"),
            ArtistSong("Lana Del Rey", "https://media.themusic.com.au/images/standard/Artists/L/lana-del-rey/lana-del-rey-did-you-know.990x660.jpg", "https://i.scdn.co/image/ab67616d00001e020fa3aa7c15a3d57b3c6f74e9", "Summertime Sadness", "Born to Die"),
            ArtistSong("Lana Del Rey", "https://media.themusic.com.au/images/standard/Artists/L/lana-del-rey/lana-del-rey-did-you-know.990x660.jpg", "https://i.scdn.co/image/ab67616d00001e021624590458126fc8b8c64c2f", "Blue Jeans", "Ultraviolence"),
        ),
        listOf(
            ArtistSong("Tame Impala", "https://i0.wp.com/sinusoidalmusic.com/wp-content/uploads/2023/03/Web-capture_10-3-2023_194552_i1.wp.com_.jpeg?fit=1684%2C945&ssl=1", "https://i.scdn.co/image/ab67616d0000b2739169478a2159b97202ef35b0", "Let It Happen", "Currents"),
            ArtistSong("Tame Impala", "https://i0.wp.com/sinusoidalmusic.com/wp-content/uploads/2023/03/Web-capture_10-3-2023_194552_i1.wp.com_.jpeg?fit=1684%2C945&ssl=1", "https://i.scdn.co/image/ab67616d0000b2739e1cfc756886ac782e363d79", "The Less I Know the Better", "Currents"),
            ArtistSong("Tame Impala", "https://i0.wp.com/sinusoidalmusic.com/wp-content/uploads/2023/03/Web-capture_10-3-2023_194552_i1.wp.com_.jpeg?fit=1684%2C945&ssl=1", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQy07EW5VPnMshmSD9_Gy2kFRmm4X3_1ckmutnBnPx9-GqHyI8isKu0tnhmwJL9ioUhynE&usqp=CAU", "Elephant", "Lonerism"),
            ArtistSong("Tame Impala", "https://i0.wp.com/sinusoidalmusic.com/wp-content/uploads/2023/03/Web-capture_10-3-2023_194552_i1.wp.com_.jpeg?fit=1684%2C945&ssl=1", "https://i.scdn.co/image/ab67616d0000b273370c12f82872c9cfaee80193", "Feels Like We Only Go Backwards", "Currents"),
        ),
        listOf(
            ArtistSong("Nico", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "I'm Not Saying", "Chelsea Girls"),
            ArtistSong("Nico", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "I'll Keep It with Mine", "Chelsea Girls"),
            ArtistSong("Nico", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "The Last Mile", "Chelsea Girls"),
            ArtistSong("Nico", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "https://m.media-amazon.com/images/M/MV5BNjIxYzRiMTgtN2Y2Ni00Zjg0LTkxOWEtMTg1Y2UxZjliM2MwL2ltYWdlXkEyXkFqcGdeQXVyNDkzNTM2ODg@._V1_.jpg", "It Was a Pleasure Then", "Chelsea Girls"),
        ),
    )

    val browseCategories: List<BrowseCategory> = listOf(
        BrowseCategory("https://pyxis.nymag.com/v1/imgs/3a3/b1f/2141226b8ab1ae07afe4b541ee0d2b0825-11-yic-pop-essay.rsocial.w1200.jpg", "Pop"),
        BrowseCategory("https://images.saymedia-content.com/.image/t_share/MTgzNjE1MzI5MDYxMTE5NzA1/best-modern-rock-bands.jpg", "Rock"),
        BrowseCategory("https://neonmusic.online/wp-content/uploads/2023/04/music-3264716_1280.jpg", "Jazz"),
        BrowseCategory("https://uproxx.com/wp-content/uploads/2018/02/hip-hop-grid-uproxx.jpg", "Hip Hop"),
        BrowseCategory("https://www.wideopencountry.com/wp-content/uploads/sites/4/2017/04/eric.jpg?fit=798%2C526", "Country"),
        BrowseCategory("https://c02.purpledshub.com/uploads/sites/43/2021/06/What-is-blues-music--1def93e.jpg", "Blues"),
        BrowseCategory("https://images.unsplash.com/photo-1624703307604-744ec383cbf4?q=80&w=2070&auto=format&fit=crop&ixlib=rb-4.0.3", "Electronic"),
        BrowseCategory("https://i.guim.co.uk/img/media/b34325085c62cb49ec9b528b5586696100cecfa9/0_0_4000_2667/master/4000.jpg?width=700&quality=85&auto=format&fit=max", "Classical"),
        BrowseCategory("https://cdn.britannica.com/73/101873-050-D341E939/Bob-Marley-1978.jpg", "Reggae"),
        BrowseCategory("https://ichef.bbci.co.uk/images/ic/480xn/p06y1mg4.jpg", "Folk"),
    )
}
