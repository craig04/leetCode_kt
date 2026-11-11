package cn_solution

fun findMirrorException(nums: IntArray): Int {
    val set = nums.toHashSet()
    return nums.firstOrNull { num ->
        var x = num
        var r = 0
        while (x != 0) {
            r = r * 10 + x % 10
            x /= 10
        }
        r !in set
    } ?: -1
}