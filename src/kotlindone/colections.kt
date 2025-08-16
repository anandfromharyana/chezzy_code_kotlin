package kotlindone

import java.util.TreeMap


fun main() {

    val nums = mutableListOf(1,2,3,4,5)
    println(nums.indexOf(22))
    nums.add(33)
    nums.addAll(nums)
    println(nums)


    val mapss = TreeMap<Int,String >()
    mapss.put(2,"ffdf")
    mapss.put(44,"ffdf")
    mapss.put(4,"ffdf")
    mapss.put(77,"ffdf")

    println(mapss)
}

