package kotlindone
//
//fun main() {
//    val day = dayz.sunday
//  //  println(day)
//
//    for (i in dayz.values() ){
//        println(i)
//    }
//
//}
//
//enum class dayz {
//    monday ,
//    tuesday ,
//    wednesday,
//    thursday  ,
//    friday ,
//    saturday ,
//    sunday ,
//


fun main() {

    val tile : Tile = red("Anand",33)
    val tile1 : Tile = blue(33)

   // println("${tile.type }")
    println(tile1)
}


sealed class Tile {
 }

class red(val type: String , val points: Int  ) : Tile() {

}
class blue( val points: Int  ) : Tile() {

}