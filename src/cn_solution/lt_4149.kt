package cn_solution

private fun extremumRatioSum(nums: IntArray): Long {
    var pre = -1
    var len = 0L
    return nums.sumOf {
        if (it != pre)
            len = 0
        pre = it
        ++len
    }
}