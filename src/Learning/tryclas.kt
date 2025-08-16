package Learning

fun main() {

    val arr : Array<jeevjabtu> = arrayOf(pengwain(), penwin())

    for (obj in arr ){
        println(obj.breadth())
    }
}


interface jeevjabtu {
    fun breadth (){
        println("they can breadth")
    }
}



abstract class animal : jeevjabtu {
    abstract fun walk();
}

abstract class bird {
    abstract fun fly();
}


class pengwain : animal()  {
    override fun walk() {
        println("can walk")
    }

    override fun breadth() {
        println("can breathe")
    }
}



interface animall : jeevjabtu {
    fun walk();
}

interface birdd  : jeevjabtu{
    fun fly();
}
interface aquatic : jeevjabtu {
    fun swim();
}


interface pengwin : animall, birdd {
    override fun walk() {
        println("can walk")
    }

    override fun fly() {
        println(" can fly")
    }
}

class penwin : pengwin{

}

class duck : animall , birdd , aquatic{
    override fun walk() {
         println("can walk on the earth")
    }

    override fun fly() {
         println("can fly aslo")
    }

    override fun swim() {
        println("can swim also")
    }
}


