fun main() {
    // Prints a triangle: one star in the first row and five in the last.
    for (row in 1..5) {
        for (column in 1..row) {
            print("*")
        }
        println()
    }

    // The same triangle with the standard library.
    for (row in 1..5) println("*".repeat(row))
}
