package cn_solution

import kotlin.math.abs

fun kthRemainingInteger(nums: IntArray, queries: Array<IntArray>): IntArray {
    val pos = nums.indices.filter { nums[it] % 2 == 0 }
    fun higher(x: Int) = abs(pos.binarySearch(x) + 1)
    return IntArray(queries.size) {
        var (l, r, k) = queries[it]
        l = higher(l - 1)
        r = higher(r)
        val start = l
        while (l < r) {
            val m = (l + r) shr 1
            if (nums[pos[m]] / 2 - (m - start) - 1 < k)
                l = m + 1
            else
                r = m
        }
        (k + r - start) * 2
    }
}