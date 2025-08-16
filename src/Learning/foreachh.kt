package Learning


fun main() {

    var stime = System.currentTimeMillis()
    var etime = System.currentTimeMillis()

    println(-stime+etime)
    var nums : List<Int> = listOf(1,2,3,4,5,6,7,8)
    println(isodd(2))



    var newlist : List<Int> = nums.filter(::isodd)
    println(newlist)
}

fun isodd( a : Int) : Boolean{
    return a % 2 != 0
}