package kotlindone

fun main() {
//    val ob = Calcuater()
//    println(ob.add(2,4))

    val a = Personn("Anand ",-21)
    println(a.name)



    println()
    println(a.age)
}

class Personn (namepara : String, agepara :Int){
    var name : String = namepara
//        get(){
//            return field+"Verma"
//        }
get() = field + "Anansdddd"

    var age : Int = agepara
        set(value) {

            if (value>0){
              field = value
            }else{
                println("age cant be negative")
            }
        }
}















class Calcuater{
    lateinit var message: String
    fun add(a : Int , b : Int  ) : Int{
        return a+b ;
    }
    fun multi(a : Int , b : Int) : Int{
        return a*b;
    }
}