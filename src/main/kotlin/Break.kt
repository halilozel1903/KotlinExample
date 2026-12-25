fun main() {
    // `break` ends the loop. Prints 1 to 4.
    for (number in 1..8) {
        if (number == 5) break
        println(number)
    }

    // A label ends the outer loop from inside the inner one.
    outer@ for (row in 1..5) {
        for (column in 1..3) {
            if (column == 3) break@outer
            println("row $row, column $column")
        }
    }
}
