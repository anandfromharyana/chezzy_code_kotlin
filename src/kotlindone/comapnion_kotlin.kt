package kotlindone

fun main() {
    var pizza1 = Pizza.factory.create("Peppy")

    println(pizza1)

}



// Factory Pattern


class Pizza(val type: String , val topping : String){

    object factory{

        fun create(pizzatype : String) : Pizza {
            return when(pizzatype){
                "Tomato" -> Pizza("Tomato","Tomato , cheese")
                "Peppy" -> Pizza("Panner farm","Panner , Cheese Brust , Onion , tomato")
                else -> Pizza("Basic","Onion , cheese")
            }
        }


    }override fun toString(): String {
        return  "Pizza (type = ${type} , topping = $topping ) "
    }
}















class A {
  companion  object a {
      @JvmStatic
        fun f(){
            println("Companion Object")
        }
    }


     object b {
        fun d(){
            println("Not companon ")
        }
    }
}

