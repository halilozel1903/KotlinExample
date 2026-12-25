fun main() {
    print("Your name: ")
    val name = readln()
    print("Your age: ")
    // toIntOrNull returns null instead of throwing when the text is not a number.
    val age = readln().toIntOrNull()
    println(if (age == null) "$name, that is not a number." else "$name is $age years old.")
}
