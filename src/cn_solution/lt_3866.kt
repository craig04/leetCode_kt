package cn_solution

fun firstUniqueEven(nums: IntArray): Int {
    val map = nums.asIterable().groupingBy { it }.eachCount()
    return nums.firstOrNull { it % 2 == 0 && map[it] == 1 } ?: -1
}