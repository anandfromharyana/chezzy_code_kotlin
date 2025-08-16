package Learning

fun main() {
    val str : String? = "fyfy"

    println(str?.toUpperCase() );
    // let
    // !!
    // !?
}





























fun twoSum(nums: IntArray, target: Int): IntArray {

    var arr  = intArrayOf()
    for(i in nums){
        println(i)

        var t = i+1

        while (t < nums.size){
            println("t")

            if (nums[i]+nums[t] == target ){
                var a = i
                var b = t
                arr   = intArrayOf(a,b)
                println("$a   $b")

            }

            t += 1
        }


    }
    return arr
}

fun addedInteger(nums1: IntArray, nums2: IntArray): Int {

    var n = nums1.size
    var sum1 = 0
    var sum2 = 0
    for(i in 0 until n ){
        sum1 = sum1 + nums1[i]
        sum2 = sum2 + nums2[i]
    }

    var result = sum1 - sum2
    result = result / n

    return result
}