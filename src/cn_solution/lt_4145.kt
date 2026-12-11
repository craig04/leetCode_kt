package cn_solution

private fun countSubarrays(nums: IntArray): Int {
    return nums.size - nums.toHashSet().size
}