package cn_solution

fun gcdSum(nums: IntArray): Long {
    fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)
    var max = 0
    val pre = IntArray(nums.size) {
        max = maxOf(max, nums[it])
        gcd(max, nums[it])
    }
    pre.sort()
    var i = 0
    var j = pre.lastIndex
    var ans = 0L
    while (i < j)
        ans += gcd(pre[i++], pre[j--])
    return ans
}