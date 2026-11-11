package cn_solution

import kotlin.math.abs

fun minimumAverageDifference(nums: IntArray): Int {
    val n = nums.size
    var pre = 0L
    var suf = nums.sumOf(Int::toLong)
    return nums.indices.minBy { i ->
        pre += nums[i]
        suf -= nums[i]
        abs(pre / (i + 1) - suf / maxOf(1, n - i - 1))
    }
}