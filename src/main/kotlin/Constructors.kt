private class Car(val model: String, val year: Int, val owner: String?) {
    // A secondary constructor has to call the primary one.
    constructor(model: String, year: Int) : this(model, year, owner = null)

    override fun toString() = "$model ($year), owner: ${owner ?: "none"}"
}

fun main() {
    println(Car("Audi Q7", 2015, "Halil"))
    println(Car("Ferrari", 2000))
}
