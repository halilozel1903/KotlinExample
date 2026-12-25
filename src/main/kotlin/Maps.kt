fun main() {
    // A map finds a value by its key.
    val licensePlates = mutableMapOf(6 to "Ankara", 34 to "Istanbul")
    licensePlates[58] = "Sivas"
    println(licensePlates[58]) // Sivas
    println(licensePlates[99]) // null
    println(licensePlates.getOrDefault(99, "Unknown"))

    for ((code, city) in licensePlates) {
        println("$code: $city")
    }
}
