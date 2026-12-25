fun main() {
    val a = 10
    val b = 4
    println("$a + $b = ${a + b}")
    println("$a - $b = ${a - b}")
    println("$a * $b = ${a * b}")
    println("$a / $b = ${a / b}") // 2, because dividing integers drops the fraction.
    println("$a % $b = ${a % b}") // 2, the remainder.
    println("$a / $b = ${a.toDouble() / b}") // 2.5
}
