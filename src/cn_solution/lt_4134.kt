package cn_solution

fun simulateArray(nums: IntArray, k: Int): IntArray {
    fun simulate(x: Int) {
        var pre = Int.MAX_VALUE
        for (i in nums.indices) {
            var add = 0
            if (nums[i] > pre)
                add += x
            if (i != nums.lastIndex && nums[i] <= nums[i + 1])
                add -= x
            pre = nums[i]
            nums[i] += add
        }
    }
    simulate(1)
    if (k != 1)
        simulate(k - 1)
    return nums
}