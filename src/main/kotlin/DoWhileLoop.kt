fun main() {
    // The condition comes after the body, so the body runs at least once.
    var number = 1
    do {
        println("do-while: $number")
        number++
    } while (number >= 10)
}
