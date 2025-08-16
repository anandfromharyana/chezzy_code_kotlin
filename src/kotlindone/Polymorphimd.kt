package kotlindone

fun main() {
    val obj : shape = shape()
    var sqr : shape = square(5.0 )

    val shup   = arrayOf(circle(3.0) , square(5.3) )

    calcualteareas(shup)
//    println(obj.area())
//    println(sqr.area())

}

fun calcualteareas(shape: Array<shape>){

    for (sh in shape){
        println(sh.area())
    }
}

open class shape(){
    open fun area() : Double {

        return 0.0
    }
}

class circle(val  radius : Double) : shape(){
    override fun area(): Double {
        return 22/7*radius*radius
    }
}

class square(val side : Double) : shape(){
    override fun area(): Double {
        return side*side
    }
}