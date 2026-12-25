// Functions can share a name when their parameters differ in type or number.
private fun subtract(a: Int, b: Int) = a - b

private fun subtract(a: Int, b: Int, c: Int) = a - b - c

private fun subtract(a: Double, b: Double) = a - b

fun main() {
    println(subtract(10, 5)) // 5
    println(subtract(10, 5, 10)) // -5
    println(subtract(1.5, 0.5)) // 1.0
}
