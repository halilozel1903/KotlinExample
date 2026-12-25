data class Student(val name: String, val surname: String, val age: Int, val city: String)

fun main() {
    // A data class gets toString, equals, hashCode and copy from its properties.
    val first = Student("Halil", "Özel", 25, "Istanbul")
    val second = first.copy(name = "İbrahim", city = "Sivas")
    println(first)
    println(second)
    println(first == second) // false
    println(first == first.copy()) // true

    val (name, surname) = first
    println("$name $surname")
}
