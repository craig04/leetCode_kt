package cn_solution

fun longestArithmetic(nums: IntArray): Int {
    val n = nums.size
    val a = ArrayList<IntArray>()
    var i = 0
    var ans = 0
    while (i != n - 1) {
        var j = i + 1
        val d = nums[j] - nums[i]
        while (j + 1 != n && nums[j + 1] - nums[j] == d)
            j++
        val len = j - i + 1
        a += intArrayOf(i, j, len, d)
        ans = maxOf(ans, len + 1)
        if (i >= 2 && nums[i] - nums[i - 2] == 2 * d)
            ans = maxOf(ans, len + 2)
        if (j <= n - 3 && nums[j + 2] - nums[j] == 2 * d)
            ans = maxOf(ans, len + 2)
        i = j
    }
    if (ans >= n)
        return n
    for (t in 0 until a.size - 3) {
        val (_, j, l, x) = a[t]
        val (p, _, m, y) = a[t + 3]
        if (x == y && p == j + 2 && nums[p] - nums[j] == 2 * x)
            ans = maxOf(ans, l + m + 1)
    }
    return ans
}