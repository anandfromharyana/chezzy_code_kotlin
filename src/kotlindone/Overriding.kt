package kotlindone



fun main() {
    val myphone = mobile("Anand")
     val string = myphone.name
   // println( string)
    myphone.modelname()
    println(myphone.toString())

}
open  class  mobile (type : String){
   open val name : String = "mobile"
    open fun modelname(){
        println("new")
    }


    override fun toString(): String {
        return "Any is the parent of the all class  , means sabka baap h ye "
    }
}

open class oneplus(prartype : String) : mobile(prartype){
   override val name : String = "one plus"
    var newpara : String = prartype
   override fun modelname() {
       println(newpara + " " + name + " 10t"  )
   }

}

open class redmi : mobile("5g"){
   override var name : String = "redmi"
   override fun  modelname(){
        println(name+" 11")
    }
}
