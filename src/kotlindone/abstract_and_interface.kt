package kotlindone

fun main() {

    val arr =  arrayOf(Square(4.0), Circle(4.0), Traiangle(4.0,4.0 ))
    drageobject(arr)

}

class player(val string: String){
    fun drag() = println("$string is dragging")
}

fun drageobject(objects : Array<Shape>){

    for (obj in objects){
        obj.drag()
    }

}


abstract class Shape {
    abstract fun area(): Double
    abstract fun drag()

}

class Circle(val radius: Double) : Shape() {
    override fun area(): Double {
        return radius * 22 / 7 * radius
    }

    override fun drag() {
        println("circle is dragging ")
    }
}

class Square(val side: Double) : Shape() {
    override fun area(): Double {
        return side * side
    }

    override fun drag() {
        println("square is dragging ")
    }
}

class Traiangle(val base: Double, val height: Double) : Shape() {

    override fun area(): Double {

        return base * height / 2
    }

    override fun drag() {
        println("triangle is dragging ")
    }
}