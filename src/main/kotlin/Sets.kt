fun main() {
    // A set has no duplicates, so Beşiktaş is there once.
    val teams = setOf("Beşiktaş", "Galatasaray", "Fenerbahçe", "Trabzonspor", "Beşiktaş")
    println(teams.size) // 4

    val more = teams.toMutableSet()
    println(more.add("Başakşehir")) // true
    println(more.add("Galatasaray")) // false, it is already there
    more.remove("Fenerbahçe")
    println(more)

    println(teams intersect more)
    println(teams - more) // [Fenerbahçe]
}
