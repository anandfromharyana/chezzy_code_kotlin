package kotlindone

fun main() {
    var arr = arrayOf(1,2,3,4)



    if (arr[3]  > 0 ){
        throw IllegalArgumentException()
    }

    try {

        println(arr[5]  )

    }
    catch (e : Exception  ){
        println()
        println()
        println()
        println(e)
    }

}