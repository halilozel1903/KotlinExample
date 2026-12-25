// The primary constructor can declare the properties of the class.
private class Team(val name: String, val founded: Int, val colors: List<String>) {
    init {
        // Runs for each new object.
        require(colors.isNotEmpty()) { "A team has at least one color." }
    }

    fun describe() = "$name, founded in $founded, plays in ${colors.joinToString(" and ")}."
}

fun main() {
    println(Team("Beşiktaş", 1903, listOf("black", "white")).describe())
    println(Team("Trabzonspor", 1967, listOf("claret", "blue")).describe())
}
