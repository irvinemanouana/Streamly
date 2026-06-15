package fr.nocapp.streamly.core.model

enum class AnimeGenre(val id: Int, val displayName: String) {
    ALL(0, "All"),
    ACTION(1, "Action"),
    ADVENTURE(2, "Adventure"),
    COMEDY(4, "Comedy"),
    DRAMA(8, "Drama"),
    FANTASY(10, "Fantasy"),
    HORROR(14, "Horror"),
    ROMANCE(22, "Romance"),
    SCI_FI(24, "Sci-Fi"),
    SLICE_OF_LIFE(36, "Slice of Life"),
    THRILLER(41, "Thriller"),
}