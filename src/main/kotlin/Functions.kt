private fun add(a: Int, b: Int): Int {
    return a + b
}

// The same function with an expression body. Kotlin infers the return type.
private fun addShort(a: Int, b: Int) = a + b

// A parameter can have a default value, and a function without a return type returns Unit.
private fun greet(name: String = "everyone") {
    println("Hello, $name!")
}

fun main() {
    println(add(10, 25))
    println(addShort(10, 25))
    greet()
    greet(name = "Halil")
}
