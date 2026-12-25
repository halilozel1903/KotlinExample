private fun describe(number: Int): String = when (number) {
    // The first branch that matches wins.
    1 -> "one"
    2 -> "two"
    3, 4 -> "three or four"
    in 5..8 -> "between five and eight"
    else -> "something else"
}

fun main() {
    for (number in listOf(1, 3, 7, 42)) {
        println("$number is ${describe(number)}.")
    }

    // Without an argument, each branch has its own condition.
    val temperature = 31
    val weather = when {
        temperature < 10 -> "cold"
        temperature < 25 -> "mild"
        else -> "hot"
    }
    println("$temperature degrees is $weather.")
}
