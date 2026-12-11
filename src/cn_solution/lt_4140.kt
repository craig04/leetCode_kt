package cn_solution

private fun countPairs(nums: IntArray, d: Int): Long {
    val cnt = IntArray(82)
    return nums.indices.sumOf { i ->
        if (i >= d)
            cnt[nums[i - d]]++
        var sum = 0
        while (nums[i] != 0) {
            sum += nums[i] % 10
            nums[i] /= 10
        }
        nums[i] = sum
        0L + cnt[nums[i]]
    }
}