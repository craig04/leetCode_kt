package cn_solution

fun wiggleMaxLength(nums: IntArray): Int {
    var pre = 0
    return (1 until nums.size).count { i ->
        val cur = nums[i - 1].compareTo(nums[i])
        if (cur == 0 || cur == pre)
            return@count false
        pre = cur
        true
    } + 1
}