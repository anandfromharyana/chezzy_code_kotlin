package kotlindone

class Oops {
   public fun x (a : Int , b : Int) :Int {
       val ans = a+b ;
        return ans
    }

    public fun ans (str :String ) : String {
        return str
    }
}

fun main() {
    val x = Oops()

     println(x.x(4,6))
     println(x.ans("dsd"))
}


