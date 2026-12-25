import kotlin.math.PI

// Each shape calculates its area in its own way.
sealed interface Shape {
    val area: Double
}

data class Circle(val radius: Double) : Shape {
    override val area get() = PI * radius * radius
}

data class Rectangle(val width: Double, val height: Double) : Shape {
    override val area get() = width * height
}

fun main() {
    val shapes: List<Shape> = listOf(Circle(1.0), Rectangle(2.0, 3.0))
    // The code only knows about Shape, and each object uses its own area.
    for (shape in shapes) {
        println("$shape has an area of %.2f".format(shape.area))
    }
}
