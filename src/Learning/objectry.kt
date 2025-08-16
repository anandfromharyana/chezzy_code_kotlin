package Learning

fun main() {
//    var c = a.x
//
//    var d = a.x ;
//
//    println(c)
//   var cc = b.s()
//    println(cc)


    sharinglikes.display();

    sharinglikes.increase_ytlikes()
    sharinglikes.increase_ytlikes()
    sharinglikes.increase_ytlikes()
    sharinglikes.display()

}
//
//object  a {
//    var x = 10
//}
//
//object b {
//   private var x = 11 ;
//
//    fun s () : Int {
//        println(x)
//
//        return x;
//    }
//}

object sharinglikes {

    private var instalike = 0;
    private var ytliks = 0;

    fun increase_instalike() {
        instalike++;
    }

    fun increase_ytlikes() {
        ytliks++;
    }

    fun display() {
        println("Instalike = $instalike  + Ytlike = $ytliks")
    }

}