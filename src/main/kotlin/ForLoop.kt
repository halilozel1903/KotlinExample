fun main() {
    for (number in 1..3) println(number) // 1 2 3
    for (number in 0..<3) println(number) // 0 1 2, without the end
    for (number in 10 downTo 0 step 5) println(number) // 10 5 0

    val names = listOf("Halil", "İbrahim", "Yusuf")
    for (name in names) println(name)
    for ((index, name) in names.withIndex()) println("$index: $name")
}
