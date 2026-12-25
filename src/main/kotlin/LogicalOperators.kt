fun main() {
    // && is true when both sides are true, || when at least one side is.
    println(5 > 4 && 10 != 8) // true
    println(11 < 9 || 6 > 7) // false
    println(!(2 > 1)) // false

    // The right side is only evaluated when it matters, so this never divides by zero.
    val divisor = 0
    println(divisor != 0 && 10 / divisor > 1) // false
}
