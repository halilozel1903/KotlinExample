fun main() {
    val a = 5
    val b = 10

    if (a == b) {
        println("$a is equal to $b.")
    } else if (a > b) {
        println("$a is greater than $b.")
    } else {
        println("$a is less than $b.")
    }

    // `if` is an expression, so it can give a value.
    val smaller = if (a < b) a else b
    println("The smaller number is $smaller.")
}
