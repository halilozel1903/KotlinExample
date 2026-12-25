fun main() {
    // An array has a fixed size, but its elements can change.
    val numbers = intArrayOf(1, 5, 0)
    numbers[2] = numbers[0] * numbers[1] + 4
    println(numbers.joinToString()) // 1, 5, 9

    for (index in numbers.indices) {
        println("numbers[$index] = ${numbers[index]}")
    }

    val squares = Array(4) { index -> index * index }
    println(squares.contentToString()) // [0, 1, 4, 9]
}
