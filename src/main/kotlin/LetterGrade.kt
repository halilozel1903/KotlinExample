/** The midterm counts for 40 percent and the final for 60 percent. */
fun averageOf(midterm: Int, final: Int): Double {
    require(midterm in 0..100 && final in 0..100) { "A grade is between 0 and 100." }
    return (midterm * 40 + final * 60) / 100.0
}

fun letterGrade(average: Double): String = when {
    average >= 70 -> "AA"
    average >= 60 -> "BB"
    average >= 50 -> "CC"
    average >= 40 -> "DD"
    else -> "FF"
}

fun main() {
    for ((midterm, final) in listOf(100 to 100, 55 to 70, 40 to 30)) {
        val average = averageOf(midterm, final)
        println("$midterm and $final: $average, ${letterGrade(average)}")
    }
}
