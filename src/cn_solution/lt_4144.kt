package cn_solution

private fun extremumRatioSum(nums: IntArray): Double {
    var ans = 0.0
    for (i in nums.indices) {
        var min = nums[i]
        var max = nums[i]
        for (j in i until nums.size) {
            min = minOf(min, nums[j])
            max = maxOf(max, nums[j])
            ans += max * 1.0 / min
        }
    }
    return ans
}