package kotlindone


fun main() {

    var a = dataclass(1,"Anand")
    var b = dataclass(2,"Anand")

    println(a.toString())
    println(a.hashCode())

    println(b.toString())
    println(b.hashCode())

    var c = b

    println(c.toString())
    println(a==b)


}

data class dataclass( var   person : Int, var name:String) {

    override fun toString(): String {
        return "dataclass(person=$person, name='$name')"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as dataclass

        if (person != other.person) return false
        if (name != other.name) return false

        return true
    }

    override fun hashCode(): Int {
        var result = person
        result = 31 * result + name.hashCode()
        return result
    }


}