package kotlindone

fun main() {
//    val above70 = false
//    val knewcoding = false
//    println(above70&&knewcoding)
//
//    val above70 =  true
//    val knewcoding = false
//    println(above70 || knewcoding)


    // short circuitng

    var i = 10
    var j = 11
    var reslut = i == 11 || j++ == 11; // j incresed
    // var reslut = i == 11 && j++ == 11 ;
    println(i)
    println(j)
    println(reslut)
}