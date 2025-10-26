class Song(val title: String, val artist: String, val yearPublished: Int, val playCount: Int) {
    val isPopular: Boolean
        get() = playCount >= 1000

    fun description() {
        println("$title, performed by $artist, was released in $yearPublished.")
    }
}

fun main() {
    val song1 = Song("ABC", "John Doe", 2012, 1001)
    val song2 = Song("DEF", "Jone Doe", 2021, 100)

    song1.description()
    println("Popular: ${song1.isPopular}")

    song2.description()
    println("Popular: ${song2.isPopular}")
}
