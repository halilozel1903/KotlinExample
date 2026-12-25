fun main() {
    // `val` cannot be assigned again, like a final variable in Java. `var` can.
    val name = "Halil"
    var age = 20
    println("$name is $age years old.") // Halil is 20 years old.

    age++
    println("$name is $age years old.") // Halil is 21 years old.
}
