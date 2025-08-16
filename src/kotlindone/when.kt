package kotlindone

fun main() {

    // range
//  var number = 6.7
//  var  umber = 4
//    var result = number in 1.6..6.7
//    var resul  =  umber  in 1 until 4
//    println(resul)
//    println(result)

     // when
    val animal = "dog"

    val ans = when(animal){
        "Horse" -> true
        "cat" -> false


        else -> true
    }
     // println(ans)


    val num = -1 ;
    var x = -1
    val aa = when(num){
//         if (x > num){
//             x = -1
//         }
//
//
        x  -> "negative"
        in 0..9 -> "one digit"
        in 10..99 -> "two digit"
        else -> "Error"
    }
    println(aa)
}