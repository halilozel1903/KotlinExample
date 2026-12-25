// A top-level property can be used anywhere in the module. `private` limits it to this file.
private val fullName = "Halil Özel"

private fun printFullName() {
    println(fullName)
}

fun main() {
    val firstName = "Halil" // Only main can use this local variable.
    println(firstName)
    printFullName()
}
