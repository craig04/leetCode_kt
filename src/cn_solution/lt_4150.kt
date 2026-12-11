package cn_solution

fun countGoodArrays(nums: IntArray): Int {
    val modulo = 1000000007
    val dp = IntArray(102)
    dp.fill(1, 1, nums.first() + 1)
    for (i in 1 until nums.size) {
        var pre = 0
        for (j in 1..nums[i]) {
            val cur = ((pre + dp[j]) % modulo + dp[j + 1]) % modulo
            pre = dp[j]
            dp[j] = cur
        }
        dp.fill(0, nums[i] + 1, dp.size)
    }
    return dp.sumOf(Int::toLong).mod(modulo)
}