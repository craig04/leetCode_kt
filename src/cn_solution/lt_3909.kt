package cn_solution

fun compareBitonicSums(nums: IntArray): Int {
    val n = nums.size
    var i = 0
    var s = 0L
    while (i < n - 1 && nums[i] < nums[i + 1])
        s += nums[i++]
    while (++i < n)
        s -= nums[i]
    return if (s > 0) 0 else if (s < 0) 1 else -1
}