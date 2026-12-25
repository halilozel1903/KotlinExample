fun main() {
    val cities = listOf("Istanbul", "Ankara", "Izmir") // Read-only
    println(cities[0])
    println(cities + "Sivas") // A new list. The first one stays the same.

    val names = mutableListOf("Halil", "İbrahim", "Özel")
    names[2] = "Emre"
    names.add("Yusuf")
    println(names) // [Halil, İbrahim, Emre, Yusuf]
    println("Özel" in names) // false
    println(names.filter { it.length == 5 }) // [Halil, Yusuf]
}
