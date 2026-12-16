open class GeometricObject(var color: String = "white", var filled: Boolean = false) {
    override fun toString(): String {
        return "Color: $color, filled: $filled"
    }
}

class Triangle(var side1: Double = 1.0, var side2: Double = 1.0, var side3: Double = 1.0) : GeometricObject() {
    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    fun getArea(): Double {
        return 0.5 * side1 * side2
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle(
    var width: Double = 1.0,
    var height: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {
    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {
    val triangle = Triangle(3.0, 4.0, 5.0)
    println("Triangle area: ${triangle.getArea()}")
    println("Perimeter: ${triangle.getPerimeter()}")

    val rectangle = Rectangle(5.0, 4.0)
    println("Rectangle area: ${rectangle.getArea()}")
    println("Perimeter: ${rectangle.getPerimeter()}")
}
