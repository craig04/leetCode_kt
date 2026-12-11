package cn_solution


import kotlin.math.abs

class Solution_4141 {

    companion object {

        const val MAX = 10000000
        val prime = BooleanArray(MAX) { true }

        init {
            prime[0] = false
            prime[1] = false
            for (i in 2 until prime.size) {
                if (i * i >= prime.size)
                    break
                if (prime[i])
                    for (j in i * i until prime.size step i)
                        prime[j] = false
            }
        }
    }

    fun longestGoodSubsequence(nums: IntArray): Int {
        val dp = IntArray(nums.size)
        return nums.indices.maxOf { i ->
            for (j in 0 until i)
                if (prime[abs(nums[i] - nums[j])])
                    dp[i] = maxOf(dp[i], dp[j])
            ++dp[i]
        }
    }
}