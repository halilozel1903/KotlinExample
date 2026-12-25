fun main() {
    // `continue` goes on with the next turn. Prints 1, 2, 4 and 5.
    for (number in 1..5) {
        if (number == 3) continue
        println(number)
    }
}
