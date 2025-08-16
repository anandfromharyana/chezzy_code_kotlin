package Learning

fun main() {

    var emp1 = employe(22,"Amamd")


  var x =  emp1.let {
        println(it.name)
        println(it.age)
        55
    }

    println(x)

    // with
    // let
    // apply
    // run
}

class employe( var  age : Int ,var name : String ){

    init {
        age = age +1
        name = name + "verma"
    }
}


fun checkk  (str : String ) : Boolean {

    var c  = str.get(0)
    var d =  str.get(1)

    var f  = c.toInt()
    var e = d.digitToInt()

    var sum = f+e

    return sum%2 == 0

}