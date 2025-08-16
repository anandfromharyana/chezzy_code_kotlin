package Learning

import kotlin.reflect.KFunction2

fun main() {

    var fn  : (a:Double , b:Double) -> Double = ::sum

}

fun sum (a : Double ,b : Double) : Double{
    return a+b
}

fun calcc (a : Double , b: Double , fn : (Double ,Double) -> Double )  : (Double,Double )->(Double){


    return ::sum


}