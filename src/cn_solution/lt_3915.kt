package cn_solution

fun maxAlternatingSum(nums: IntArray, k: Int): Long {
    val n = nums.size
    val arr = nums.toHashSet().toIntArray()
    arr.sort()
    val m = arr.size
    val f = LongArray(n)
    val g = LongArray(n)
    val inc = LongArray(m + 1)
    val dec = LongArray(m + 1)
    fun query(a: LongArray, x: Int): Long {
        var res = 0L
        var y = x
        while (y > 0) {
            res = maxOf(res, a[y])
            y = y and (y - 1)
        }
        return res
    }

    fun update(a: LongArray, x: Int, new: Long) {
        var y = x
        while (y < a.size) {
            a[y] = maxOf(a[y], new)
            y += y and -y
        }
    }
    for (i in 0 until n) {
        if (i >= k) {
            val y = arr.binarySearch(nums[i - k]) + 1
            update(inc, m + 1 - y, f[i - k])
            update(dec, y, g[i - k])
        }
        val x = arr.binarySearch(nums[i]) + 1
        f[i] = query(dec, x - 1) + nums[i]
        g[i] = query(inc, m - x) + nums[i]
    }
    return maxOf(f.max(), g.max())
}