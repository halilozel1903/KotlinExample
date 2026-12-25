fun main() {
    val message = " We love Kotlin programming "
    println("Message: $message")
    println("Length: ${message.length}")
    println("Fifth character: ${message[4]}") // An index starts at 0.
    println(message.lowercase())
    println(message.uppercase())
    println(message.trim())
    println(message.trim().split(" ")) // [We, love, Kotlin, programming]
    println("Halil" + " " + "Özel")

    val poem = """
        A raw string keeps
        its line breaks.
    """.trimIndent()
    println(poem)
}
