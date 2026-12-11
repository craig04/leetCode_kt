package cn_solution

fun alternatingXOR(nums: IntArray, target1: Int, target2: Int): Int {
    fun plus(a: Int, b: Int) = (a + b) % 1000000007
    val map1 = HashMap<Int, Int>()
    val map2 = hashMapOf(0 to 1)
    var pre = 0
    var ans = 0
    for (i in nums.indices) {
        pre = pre xor nums[i]
        val cnt1 = map1[pre xor target2] ?: 0
        val cnt2 = map2[pre xor target1] ?: 0
        if (cnt2 != 0)
            map1.merge(pre, cnt2, ::plus)
        if (cnt1 != 0)
            map2.merge(pre, cnt1, ::plus)
        ans = plus(cnt1, cnt2)
    }
    return ans
}