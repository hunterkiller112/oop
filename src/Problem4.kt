abstract class Shape(var color: String) {
    abstract fun getArea(): Double

    override fun toString(): String {
        return "Color: $color"
    }
}

class RectangleShape(var length: Int, var width: Int, color: String) : Shape(color) {
    override fun getArea(): Double {
        return length * width.toDouble()
    }

    override fun toString(): String {
        return "Rectangle: length = $length, width = $width, color = $color"
    }
}

class TriangleShape(var base: Int, var height: Int, color: String) : Shape(color) {
    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: base = $base, height = $height, color = $color"
    }
}

fun main() {
    val rectangle: Shape = RectangleShape(5, 4, "blue")
    val triangle: Shape = TriangleShape(3, 5, "red")

    println(rectangle.getArea())
    println(triangle.getArea())
}
