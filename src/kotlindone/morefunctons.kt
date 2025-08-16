package kotlindone

fun main() {
    println(aadd(2.3, 3))
    println(aadd(2.2, 3.3))

    var fn: (x: Double, y: Int) -> Double = ::aadd       // storing 

    println(fn(4.5, 6))
    //    fn(4 , 6.6) not possible


    // println(add(y= 4 , x =4 ))     // name aggument   called fromm the other file

}

fun aadd(x: Double, y: Int): Double = x + y
fun aadd(x: Double, y: Double): Double = x + y