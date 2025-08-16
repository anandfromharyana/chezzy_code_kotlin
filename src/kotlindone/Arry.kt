package kotlindone

fun main() {
    var arr = arrayOf("one","df","Dfdf")
    var bar = arrayOf(1,2,3,4,5)
    var aa = arrayOf("Rtr1",5,3,76)

    for (         (i,e:String) in arr.withIndex()){
        println("$e-$i")
    }

    for (i in 1 ..aa.size-1 )  {
        println(aa.get(i))
    }
}