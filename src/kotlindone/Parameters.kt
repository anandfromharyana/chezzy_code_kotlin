package kotlindone

fun main() {
    var x = 39 ;
     val y = 3 ;
    println(add(x,y))
    evenodd(x)

    println(primecheck(add(x,y)))
}

fun add(x : Int = 4 , y :Int) = x + y     // default 4


fun evenodd(x : Int){
    //x = 3 //  val type
    if (x%2 == 0 ) {
        println("even")
    }else println("odd")
 
}


fun primecheck(x:Int) : Boolean {
    for(i in 2..x step 1){
        if (x%i == 0 ){
            return false
        }
    }
    return true
}