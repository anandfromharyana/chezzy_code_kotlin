package kotlindone
fun main() {
//    var  i = 9 ;
//    println(i.plus(9))
//    println(i)

    val anand = Person("A" , 21)
    val rashmi = Person("b" , 12)

    println(anand.canvote())                   
    println(rashmi.canvote())

}
 
class Person(val name : String , var age : Int  ) {

    // methods
    fun canvote() : Boolean{
        return age >= 18

    }
}
