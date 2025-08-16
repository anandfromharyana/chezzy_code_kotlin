package Leeete

fun buildArray(nums: IntArray): IntArray {
    val ans = IntArray(nums.size)

    for (i in 0 until  nums.size ){
        ans.set(nums.get(nums.get(i),),i)

    }

    return ans ;


}

fun main() {
    val nums = IntArray(6)
    nums.set(0,2)
    nums.set(1,4)
    nums.set(2,1)
    nums.set(3,0)
    nums.set(4,5)
    nums.set(5,3)
    buildArray(nums)

}