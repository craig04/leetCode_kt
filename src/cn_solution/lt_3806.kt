package cn_solution

fun maximumAND(nums: IntArray, k: Int, m: Int): Int {
    val max = nums.max() + k / m
    var ans = 0
    val cnt = IntArray(nums.size)
    for (bit in 31 - max.countLeadingZeroBits() downTo 0) {
        val next = 1.shl(bit).or(ans)
        for (i in nums.indices) {
            val mask = 1.shl(32 - nums[i].inv().and(next).countLeadingZeroBits()) - 1
            cnt[i] = next.and(mask) - nums[i].and(mask)
        }
        cnt.sort()
        var ops = 0L
        for (i in 0 until m)
            ops += cnt[i]
        if (ops <= k)
            ans = next
    }
    return ans
}