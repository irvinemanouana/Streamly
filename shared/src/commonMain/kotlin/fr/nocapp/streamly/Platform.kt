package fr.nocapp.streamly

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform